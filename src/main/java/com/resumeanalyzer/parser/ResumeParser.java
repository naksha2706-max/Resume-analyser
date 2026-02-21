package com.resumeanalyzer.parser;

import com.resumeanalyzer.model.ResumeData;
import java.io.File;
import java.io.InputStream;

/**
 * Interface for parsing resume documents and extracting structured data.
 */
public interface ResumeParser {
    
    /**
     * Parse a resume file and extract structured data.
     * 
     * @param file Resume file (PDF or DOCX)
     * @return Structured resume data
     * @throws com.resumeanalyzer.exception.UnsupportedFormatException if file format is not supported
     * @throws com.resumeanalyzer.exception.CorruptedFileException if file cannot be read
     * @throws com.resumeanalyzer.exception.ParsingException if extraction fails
     */
    ResumeData parseResume(File file);
    
    /**
     * Parse a resume from an input stream.
     * 
     * @param inputStream Resume file input stream
     * @param filename Original filename (used to determine format)
     * @return Structured resume data
     * @throws com.resumeanalyzer.exception.UnsupportedFormatException if file format is not supported
     * @throws com.resumeanalyzer.exception.CorruptedFileException if file cannot be read
     * @throws com.resumeanalyzer.exception.ParsingException if extraction fails
     */
    ResumeData parseResume(InputStream inputStream, String filename);
    
    /**
     * Extract raw text from a resume file.
     * 
     * @param file Resume file (PDF or DOCX)
     * @return Extracted text content
     * @throws com.resumeanalyzer.exception.UnsupportedFormatException if file format is not supported
     * @throws com.resumeanalyzer.exception.CorruptedFileException if file cannot be read
     */
    String extractText(File file);
}
