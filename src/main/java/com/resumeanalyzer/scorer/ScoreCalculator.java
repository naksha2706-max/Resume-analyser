package com.resumeanalyzer.scorer;

import com.resumeanalyzer.model.JobRequirements;
import com.resumeanalyzer.model.ResumeData;
import com.resumeanalyzer.model.ScoreBreakdown;

/**
 * Interface for calculating ATS compatibility scores.
 */
public interface ScoreCalculator {
    
    /**
     * Calculate comprehensive score breakdown for a resume against job requirements.
     * 
     * @param resume Parsed resume data
     * @param jobRequirements Parsed job requirements
     * @return Score breakdown with all sub-scores and composite score
     */
    ScoreBreakdown calculateScores(ResumeData resume, JobRequirements jobRequirements);
    
    /**
     * Calculate keyword match score (0-100).
     * 
     * @param resume Parsed resume data
     * @param jobRequirements Parsed job requirements
     * @return Keyword match score
     */
    int calculateKeywordMatchScore(ResumeData resume, JobRequirements jobRequirements);
    
    /**
     * Calculate formatting score (0-100).
     * 
     * @param resume Parsed resume data
     * @return Formatting score
     */
    int calculateFormattingScore(ResumeData resume);
    
    /**
     * Calculate impact metrics score (0-100).
     * 
     * @param resume Parsed resume data
     * @return Impact metrics score
     */
    int calculateImpactMetricsScore(ResumeData resume);
    
    /**
     * Calculate India-market relevance score (0-100).
     * 
     * @param resume Parsed resume data
     * @return India relevance score
     */
    int calculateIndiaRelevanceScore(ResumeData resume);
}
