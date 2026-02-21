package com.resumeanalyzer.analyzer;

import com.resumeanalyzer.model.JobRequirements;
import com.resumeanalyzer.model.ResumeData;
import com.resumeanalyzer.model.SkillGapReport;

/**
 * Interface for analyzing skill gaps between resume and job requirements.
 */
public interface SkillGapAnalyzer {
    
    /**
     * Analyze skill gaps and identify existing skills, missing skills, and India-specific advantages.
     * 
     * @param resume Parsed resume data
     * @param jobRequirements Parsed job requirements
     * @return Skill gap report with three-tier categorization
     */
    SkillGapReport analyzeSkillGaps(ResumeData resume, JobRequirements jobRequirements);
}
