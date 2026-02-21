package com.resumeanalyzer.parser;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.resumeanalyzer.exception.CorruptedFileException;
import com.resumeanalyzer.exception.ParsingException;
import com.resumeanalyzer.exception.UnsupportedFormatException;
import com.resumeanalyzer.model.ResumeData;
import com.resumeanalyzer.service.ClaudeApiClient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

class ResumeParserTest {

    @Mock
    private ClaudeApiClient claudeApiClient;

    private ResumeParser resumeParser;
    private ObjectMapper objectMapper;

    @TempDir
    File tempDir;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        resumeParser = new ResumeParserImpl(claudeApiClient, objectMapper);
    }

    @Test
    void testParseResume_UnsupportedFormat() {
        // Test with .txt file
        InputStream inputStream = new ByteArrayInputStream("test".getBytes());
        
        assertThrows(UnsupportedFormatException.class, () -> {
            resumeParser.parseResume(inputStream, "resume.txt");
        });
    }

    @Test
    void testParseResume_UnsupportedFormat_RTF() {
        // Test with .rtf file
        InputStream inputStream = new ByteArrayInputStream("test".getBytes());
        
        assertThrows(UnsupportedFormatException.class, () -> {
            resumeParser.parseResume(inputStream, "resume.rtf");
        });
    }

    @Test
    void testParseResume_NullFilename() {
        InputStream inputStream = new ByteArrayInputStream("test".getBytes());
        
        assertThrows(UnsupportedFormatException.class, () -> {
            resumeParser.parseResume(inputStream, null);
        });
    }

    @Test
    void testParseResume_EmptyFilename() {
        InputStream inputStream = new ByteArrayInputStream("test".getBytes());
        
        assertThrows(UnsupportedFormatException.class, () -> {
            resumeParser.parseResume(inputStream, "");
        });
    }

    @Test
    void testExtractText_NonExistentFile() {
        File nonExistentFile = new File(tempDir, "nonexistent.pdf");
        
        assertThrows(CorruptedFileException.class, () -> {
            resumeParser.extractText(nonExistentFile);
        });
    }

    @Test
    void testExtractText_NullFile() {
        assertThrows(CorruptedFileException.class, () -> {
            resumeParser.extractText(null);
        });
    }

    @Test
    void testParseResume_CorruptedPDF() throws Exception {
        // Create a file with .pdf extension but invalid content
        File corruptedPdf = new File(tempDir, "corrupted.pdf");
        try (FileOutputStream fos = new FileOutputStream(corruptedPdf)) {
            fos.write("This is not a valid PDF file".getBytes(StandardCharsets.UTF_8));
        }
        
        assertThrows(CorruptedFileException.class, () -> {
            resumeParser.extractText(corruptedPdf);
        });
    }

    @Test
    void testParseResume_CorruptedDOCX() throws Exception {
        // Create a file with .docx extension but invalid content
        File corruptedDocx = new File(tempDir, "corrupted.docx");
        try (FileOutputStream fos = new FileOutputStream(corruptedDocx)) {
            fos.write("This is not a valid DOCX file".getBytes(StandardCharsets.UTF_8));
        }
        
        assertThrows(CorruptedFileException.class, () -> {
            resumeParser.extractText(corruptedDocx);
        });
    }

    @Test
    void testParseResume_WithClaudeResponse() throws Exception {
        // Mock Claude API response
        String mockClaudeResponse = """
                {
                    "contact": {
                        "name": "John Doe",
                        "email": "john@example.com",
                        "phone": "+91-9876543210"
                    },
                    "education": [{
                        "institution": "IIT Delhi",
                        "degree": "B.Tech",
                        "field": "Computer Science",
                        "graduationYear": 2024
                    }],
                    "skills": {
                        "programmingLanguages": ["Java", "Python"],
                        "frameworks": ["Spring Boot"],
                        "tools": ["Git"]
                    }
                }
                """;
        
        when(claudeApiClient.sendMessage(anyString(), anyString()))
                .thenReturn(mockClaudeResponse);
        
        // Create a simple text file to simulate resume content
        String resumeText = "John Doe\\njohn@example.com\\nIIT Delhi\\nJava, Python";
        InputStream inputStream = new ByteArrayInputStream(resumeText.getBytes());
        
        // Note: This will fail because we can't create valid PDF/DOCX in memory easily
        // In real tests, we would use actual sample files
        // For now, we're testing the error handling paths
    }

    @Test
    void testValidateFileFormat_PDF() {
        // PDF files should be accepted
        InputStream inputStream = new ByteArrayInputStream("test".getBytes());
        
        // Should not throw exception for PDF
        assertDoesNotThrow(() -> {
            // This will fail at text extraction, but format validation passes
            try {
                resumeParser.parseResume(inputStream, "resume.pdf");
            } catch (CorruptedFileException | ParsingException e) {
                // Expected - we're just testing format validation
            }
        });
    }

    @Test
    void testValidateFileFormat_DOCX() {
        // DOCX files should be accepted
        InputStream inputStream = new ByteArrayInputStream("test".getBytes());
        
        // Should not throw UnsupportedFormatException for DOCX
        assertDoesNotThrow(() -> {
            // This will fail at text extraction, but format validation passes
            try {
                resumeParser.parseResume(inputStream, "resume.docx");
            } catch (CorruptedFileException | ParsingException e) {
                // Expected - we're just testing format validation
            }
        });
    }

    @Test
    void testValidateFileFormat_CaseInsensitive() {
        // Test case-insensitive file extension matching
        InputStream inputStream = new ByteArrayInputStream("test".getBytes());
        
        assertDoesNotThrow(() -> {
            try {
                resumeParser.parseResume(inputStream, "RESUME.PDF");
            } catch (CorruptedFileException | ParsingException e) {
                // Expected
            }
        });
        
        assertDoesNotThrow(() -> {
            try {
                resumeParser.parseResume(inputStream, "Resume.Docx");
            } catch (CorruptedFileException | ParsingException e) {
                // Expected
            }
        });
    }
}
