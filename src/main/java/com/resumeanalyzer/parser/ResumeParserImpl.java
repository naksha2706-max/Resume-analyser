package com.resumeanalyzer.parser;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.resumeanalyzer.exception.CorruptedFileException;
import com.resumeanalyzer.exception.ParsingException;
import com.resumeanalyzer.exception.UnsupportedFormatException;
import com.resumeanalyzer.model.ResumeData;
import com.resumeanalyzer.service.ClaudeApiClient;
import lombok.extern.slf4j.Slf4j;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Slf4j
@Component
public class ResumeParserImpl implements ResumeParser {

    private final ClaudeApiClient claudeApiClient;
    private final ObjectMapper objectMapper;

    public ResumeParserImpl(ClaudeApiClient claudeApiClient, ObjectMapper objectMapper) {
        this.claudeApiClient = claudeApiClient;
        this.objectMapper = objectMapper;
    }

    @Override
    public ResumeData parseResume(File file) {
        if (file == null || !file.exists()) {
            throw new CorruptedFileException("File does not exist or is null");
        }
        
        try (FileInputStream fis = new FileInputStream(file)) {
            return parseResume(fis, file.getName());
        } catch (IOException e) {
            throw new CorruptedFileException("Failed to read file: " + file.getName(), e);
        }
    }

    @Override
    public ResumeData parseResume(InputStream inputStream, String filename) {
        validateFileFormat(filename);
        
        // Extract raw text
        String rawText = extractTextFromStream(inputStream, filename);
        
        if (rawText == null || rawText.trim().isEmpty()) {
            throw new ParsingException("No text content could be extracted from the resume");
        }
        
        // Use Claude API to extract structured data
        ResumeData structuredData = extractStructuredData(rawText);
        
        // Set metadata
        structuredData.setResumeId(UUID.randomUUID().toString());
        structuredData.setUploadedAt(Instant.now());
        structuredData.setRawText(rawText);
        
        return structuredData;
    }
    
    private ResumeData extractStructuredData(String rawText) {
        String systemPrompt = buildSystemPrompt();
        String userMessage = buildUserMessage(rawText);
        
        try {
            String claudeResponse = claudeApiClient.sendMessage(systemPrompt, userMessage);
            
            // Parse Claude's JSON response into ResumeData
            ResumeData resumeData = objectMapper.readValue(claudeResponse, ResumeData.class);
            
            return resumeData;
        } catch (Exception e) {
            log.error("Failed to extract structured data from resume", e);
            throw new ParsingException("Failed to parse resume structure using AI", e);
        }
    }
    
    private String buildSystemPrompt() {
        return """
                You are an expert resume parser. Your task is to extract structured information from resume text.
                
                Extract the following information and return it as a JSON object:
                - contact: {name, email, phone, linkedin}
                - education: [{institution, degree, field, graduationYear, gpa}]
                - experience: [{company, role, startDate, endDate, description, achievements[]}]
                - skills: {programmingLanguages[], frameworks[], tools[], softSkills[]}
                - projects: [{title, description, technologies[], url, hackathon}]
                - certifications: [{name, issuer, date}]
                
                Rules:
                1. Return ONLY valid JSON, no additional text
                2. Use null for missing fields
                3. For dates, use ISO format (YYYY-MM-DD)
                4. Extract all skills mentioned in the resume
                5. Identify hackathon projects and set the hackathon field
                6. Extract quantifiable achievements from experience descriptions
                7. If a field is not present in the resume, omit it or use null
                
                Return the JSON object directly without markdown code blocks.
                """;
    }
    
    private String buildUserMessage(String rawText) {
        return "Extract structured information from this resume:\n\n" + rawText;
    }

    @Override
    public String extractText(File file) {
        if (file == null || !file.exists()) {
            throw new CorruptedFileException("File does not exist or is null");
        }
        
        validateFileFormat(file.getName());
        
        try (FileInputStream fis = new FileInputStream(file)) {
            return extractTextFromStream(fis, file.getName());
        } catch (IOException e) {
            throw new CorruptedFileException("Failed to read file: " + file.getName(), e);
        }
    }

    private String extractTextFromStream(InputStream inputStream, String filename) {
        String lowerFilename = filename.toLowerCase();
        
        try {
            if (lowerFilename.endsWith(".pdf")) {
                return extractTextFromPDF(inputStream);
            } else if (lowerFilename.endsWith(".docx")) {
                return extractTextFromDOCX(inputStream);
            } else {
                throw new UnsupportedFormatException("Unsupported file format: " + filename);
            }
        } catch (IOException e) {
            log.error("Error extracting text from file: {}", filename, e);
            throw new ParsingException("Failed to extract text from file: " + filename, e);
        }
    }

    private String extractTextFromPDF(InputStream inputStream) throws IOException {
        try (PDDocument document = PDDocument.load(inputStream)) {
            if (document.isEncrypted()) {
                throw new ParsingException("PDF is password-protected. Please provide an unprotected version.");
            }
            
            PDFTextStripper stripper = new PDFTextStripper();
            String text = stripper.getText(document);
            
            if (text == null || text.trim().isEmpty()) {
                throw new ParsingException("PDF appears to be image-based or empty. Please provide a text-based PDF.");
            }
            
            return text;
        } catch (IOException e) {
            throw new CorruptedFileException("Failed to read PDF file. The file may be corrupted.", e);
        }
    }

    private String extractTextFromDOCX(InputStream inputStream) throws IOException {
        try (XWPFDocument document = new XWPFDocument(inputStream)) {
            List<XWPFParagraph> paragraphs = document.getParagraphs();
            
            if (paragraphs.isEmpty()) {
                throw new ParsingException("DOCX file is empty or contains no readable text.");
            }
            
            StringBuilder text = new StringBuilder();
            for (XWPFParagraph paragraph : paragraphs) {
                String paragraphText = paragraph.getText();
                if (paragraphText != null && !paragraphText.trim().isEmpty()) {
                    text.append(paragraphText).append("\n");
                }
            }
            
            String result = text.toString().trim();
            if (result.isEmpty()) {
                throw new ParsingException("DOCX file contains no readable text.");
            }
            
            return result;
        } catch (IOException e) {
            throw new CorruptedFileException("Failed to read DOCX file. The file may be corrupted.", e);
        }
    }

    private void validateFileFormat(String filename) {
        if (filename == null || filename.trim().isEmpty()) {
            throw new UnsupportedFormatException("Filename is null or empty");
        }
        
        String lowerFilename = filename.toLowerCase();
        if (!lowerFilename.endsWith(".pdf") && !lowerFilename.endsWith(".docx")) {
            throw new UnsupportedFormatException(
                "Please upload a PDF or DOCX file. Unsupported format: " + filename
            );
        }
    }
}
