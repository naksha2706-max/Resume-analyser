package com.resumeanalyzer.parser;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.resumeanalyzer.exception.EmptyDescriptionException;
import com.resumeanalyzer.exception.ParsingException;
import com.resumeanalyzer.model.JobRequirements;
import com.resumeanalyzer.service.ClaudeApiClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Slf4j
@Component
public class JobDescriptionParserImpl implements JobDescriptionParser {

    private static final int MIN_DESCRIPTION_LENGTH = 50;
    
    private final ClaudeApiClient claudeApiClient;
    private final ObjectMapper objectMapper;

    public JobDescriptionParserImpl(ClaudeApiClient claudeApiClient, ObjectMapper objectMapper) {
        this.claudeApiClient = claudeApiClient;
        this.objectMapper = objectMapper;
    }

    @Override
    public JobRequirements parseJobDescription(String jobDescriptionText) {
        return parseJobDescription(jobDescriptionText, null, null);
    }

    @Override
    public JobRequirements parseJobDescription(String jobDescriptionText, String jobTitle, String company) {
        validateJobDescription(jobDescriptionText);
        
        // Preprocess text
        String cleanedText = preprocessText(jobDescriptionText);
        
        // Extract structured requirements using Claude
        JobRequirements requirements = extractRequirements(cleanedText);
        
        // Set metadata
        requirements.setJobId(UUID.randomUUID().toString());
        requirements.setRawText(jobDescriptionText);
        
        // Override with provided metadata if available
        if (jobTitle != null && !jobTitle.trim().isEmpty()) {
            requirements.setTitle(jobTitle);
        }
        if (company != null && !company.trim().isEmpty()) {
            requirements.setCompany(company);
        }
        
        return requirements;
    }

    private void validateJobDescription(String text) {
        if (text == null || text.trim().isEmpty()) {
            throw new EmptyDescriptionException("Job description cannot be empty");
        }
        
        if (text.trim().length() < MIN_DESCRIPTION_LENGTH) {
            throw new EmptyDescriptionException(
                "Please provide a job description with at least " + MIN_DESCRIPTION_LENGTH + " characters"
            );
        }
    }

    private String preprocessText(String text) {
        // Remove excessive whitespace
        String cleaned = text.replaceAll("\\s+", " ");
        
        // Remove special characters that might confuse parsing
        cleaned = cleaned.replaceAll("[\\x00-\\x08\\x0B\\x0C\\x0E-\\x1F]", "");
        
        return cleaned.trim();
    }

    private JobRequirements extractRequirements(String cleanedText) {
        String systemPrompt = buildSystemPrompt();
        String userMessage = buildUserMessage(cleanedText);
        
        try {
            String claudeResponse = claudeApiClient.sendMessage(systemPrompt, userMessage);
            
            // Parse Claude's JSON response into JobRequirements
            JobRequirements requirements = objectMapper.readValue(claudeResponse, JobRequirements.class);
            
            return requirements;
        } catch (Exception e) {
            log.error("Failed to extract requirements from job description", e);
            throw new ParsingException("Failed to parse job description using AI", e);
        }
    }

    private String buildSystemPrompt() {
        return """
                You are an expert job description analyzer. Your task is to extract structured requirements from job posting text.
                
                Extract the following information and return it as a JSON object:
                - title: Job title
                - company: Company name (if mentioned)
                - requiredSkills: Array of required technical skills
                - preferredSkills: Array of preferred/nice-to-have skills
                - experienceMin: Minimum years of experience (integer)
                - experienceMax: Maximum years of experience (integer, optional)
                - educationRequirements: Array of education requirements (e.g., "Bachelor's in CS")
                - domainKnowledge: Array of domain-specific knowledge areas
                - softSkills: Array of soft skills (communication, leadership, etc.)
                
                Rules:
                1. Return ONLY valid JSON, no additional text
                2. Use null for missing fields
                3. Distinguish between required and preferred skills carefully
                4. Extract all technical skills mentioned (languages, frameworks, tools)
                5. Parse experience requirements from various formats ("2-5 years", "minimum 3 years", etc.)
                6. Identify soft skills separately from technical skills
                7. Extract domain knowledge (e.g., "fintech", "healthcare", "e-commerce")
                8. If a field is not present, omit it or use null
                
                Return the JSON object directly without markdown code blocks.
                """;
    }

    private String buildUserMessage(String cleanedText) {
        return "Extract structured requirements from this job description:\n\n" + cleanedText;
    }
}
