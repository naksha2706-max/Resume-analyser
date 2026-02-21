package com.resumeanalyzer.generator;

import com.resumeanalyzer.model.*;
import com.resumeanalyzer.service.ClaudeApiClient;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Component
public class FeedbackGeneratorImpl implements FeedbackGenerator {

    private final ClaudeApiClient claudeApiClient;
    private final ObjectMapper objectMapper;

    public FeedbackGeneratorImpl(ClaudeApiClient claudeApiClient, ObjectMapper objectMapper) {
        this.claudeApiClient = claudeApiClient;
        this.objectMapper = objectMapper;
    }

    @Override
    public FeedbackReport generateFeedback(ResumeData resume, AnalysisResult analysis, AnalysisMode mode) {
        try {
            String systemPrompt = buildSystemPrompt(mode);
            String userMessage = buildUserMessage(resume, analysis);
            
            String claudeResponse = claudeApiClient.sendMessage(systemPrompt, userMessage);
            return objectMapper.readValue(claudeResponse, FeedbackReport.class);
        } catch (Exception e) {
            log.error("Failed to generate feedback", e);
            return createFallbackFeedback(analysis);
        }
    }

    private String buildSystemPrompt(AnalysisMode mode) {
        return """
                You are an experienced Indian tech recruiter providing honest, constructive feedback on resumes.
                
                Generate feedback as JSON with:
                - overallImpression: 2-3 sentence summary
                - strengths: Array of 3-5 specific strengths
                - weaknesses: Array of 3-5 areas for improvement
                - recommendations: Array of 3-5 actionable recommendations
                - indiaMarketObservations: Array of India-specific observations
                - tone: "constructive"
                
                Be direct, specific, and actionable. Use Indian tech market context.
                Return only valid JSON without markdown.
                """;
    }

    private String buildUserMessage(ResumeData resume, AnalysisResult analysis) {
        return String.format("""
                Provide recruiter feedback for this resume:
                
                Scores: Keyword Match=%d, Formatting=%d, Impact=%d, India Relevance=%d, Composite=%d
                
                Resume Summary:
                - Contact: %s
                - Education: %d entries
                - Experience: %d entries
                - Projects: %d entries
                - Skills: %s
                
                Provide honest, constructive feedback.
                """,
                analysis.getScores().getKeywordMatch(),
                analysis.getScores().getFormatting(),
                analysis.getScores().getImpactMetrics(),
                analysis.getScores().getIndiaRelevance(),
                analysis.getScores().getComposite(),
                resume.getContact() != null ? resume.getContact().getName() : "N/A",
                resume.getEducation() != null ? resume.getEducation().size() : 0,
                resume.getExperience() != null ? resume.getExperience().size() : 0,
                resume.getProjects() != null ? resume.getProjects().size() : 0,
                resume.getSkills() != null ? "Present" : "Missing"
        );
    }

    private FeedbackReport createFallbackFeedback(AnalysisResult analysis) {
        List<String> strengths = new ArrayList<>();
        List<String> weaknesses = new ArrayList<>();
        List<String> recommendations = new ArrayList<>();
        
        ScoreBreakdown scores = analysis.getScores();
        
        if (scores.getFormatting() >= 70) {
            strengths.add("Well-structured resume with clear sections");
        } else {
            weaknesses.add("Resume structure needs improvement");
            recommendations.add("Ensure all standard sections are present and clearly labeled");
        }
        
        if (scores.getImpactMetrics() >= 60) {
            strengths.add("Good use of quantifiable achievements");
        } else {
            weaknesses.add("Limited quantifiable metrics in achievements");
            recommendations.add("Add specific numbers, percentages, and measurable outcomes");
        }
        
        return FeedbackReport.builder()
                .overallImpression("Your resume shows potential but needs refinement for the Indian tech market.")
                .strengths(strengths)
                .weaknesses(weaknesses)
                .recommendations(recommendations)
                .indiaMarketObservations(List.of("Consider highlighting India-specific technical experience"))
                .tone("constructive")
                .build();
    }
}
