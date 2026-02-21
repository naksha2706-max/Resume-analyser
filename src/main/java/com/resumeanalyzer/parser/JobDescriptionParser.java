package com.resumeanalyzer.parser;

import com.resumeanalyzer.model.JobRequirements;

/**
 * Interface for parsing job descriptions and extracting requirements.
 */
public interface JobDescriptionParser {
    
    /**
     * Parse a job description text and extract structured requirements.
     * 
     * @param jobDescriptionText Raw job description text
     * @return Structured job requirements
     * @throws com.resumeanalyzer.exception.EmptyDescriptionException if text is empty or too short
     * @throws com.resumeanalyzer.exception.ParsingException if extraction fails
     */
    JobRequirements parseJobDescription(String jobDescriptionText);
    
    /**
     * Parse a job description with additional metadata.
     * 
     * @param jobDescriptionText Raw job description text
     * @param jobTitle Optional job title
     * @param company Optional company name
     * @return Structured job requirements
     */
    JobRequirements parseJobDescription(String jobDescriptionText, String jobTitle, String company);
}
