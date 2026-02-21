package com.resumeanalyzer.analyzer;

import com.resumeanalyzer.model.AnalysisMode;
import com.resumeanalyzer.model.AnalysisResult;
import com.resumeanalyzer.model.JobRequirements;
import com.resumeanalyzer.model.ResumeData;

/**
 * Interface for analyzing resumes against job requirements using mode-specific criteria.
 */
public interface AnalysisEngine {
    
    /**
     * Analyze a resume against job requirements using the specified mode.
     * 
     * @param resume Parsed resume data
     * @param jobRequirements Parsed job requirements (can be null for some modes)
     * @param mode Analysis mode (JOB_APPLICATION, HACKATHON, STARTUP_INTERNSHIP)
     * @return Complete analysis result
     */
    AnalysisResult analyze(ResumeData resume, JobRequirements jobRequirements, AnalysisMode mode);
    
    /**
     * Get the evaluation criteria for a specific analysis mode.
     * 
     * @param mode Analysis mode
     * @return Description of evaluation criteria
     */
    String getEvaluationCriteria(AnalysisMode mode);
}
