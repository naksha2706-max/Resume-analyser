package com.resumeanalyzer.analyzer;

import com.resumeanalyzer.exception.InvalidModeException;
import com.resumeanalyzer.model.*;
import com.resumeanalyzer.scorer.ScoreCalculator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Slf4j
@Component
public class AnalysisEngineImpl implements AnalysisEngine {

    private final ScoreCalculator scoreCalculator;
    private final SkillGapAnalyzer skillGapAnalyzer;

    public AnalysisEngineImpl(ScoreCalculator scoreCalculator, SkillGapAnalyzer skillGapAnalyzer) {
        this.scoreCalculator = scoreCalculator;
        this.skillGapAnalyzer = skillGapAnalyzer;
    }

    @Override
    public AnalysisResult analyze(ResumeData resume, JobRequirements jobRequirements, AnalysisMode mode) {
        if (mode == null) {
            throw new InvalidModeException("Analysis mode cannot be null");
        }
        
        // Calculate scores
        ScoreBreakdown scores = jobRequirements != null ? 
                scoreCalculator.calculateScores(resume, jobRequirements) :
                createDefaultScores(resume);
        
        // Analyze skill gaps
        SkillGapReport skillGaps = jobRequirements != null ?
                skillGapAnalyzer.analyzeSkillGaps(resume, jobRequirements) :
                createDefaultSkillGaps(resume);
        
        return AnalysisResult.builder()
                .analysisId(UUID.randomUUID().toString())
                .resumeId(resume.getResumeId())
                .jobId(jobRequirements != null ? jobRequirements.getJobId() : null)
                .mode(mode)
                .timestamp(Instant.now())
                .scores(scores)
                .skillGaps(skillGaps)
                .build();
    }

    @Override
    public String getEvaluationCriteria(AnalysisMode mode) {
        return switch (mode) {
            case JOB_APPLICATION -> """
                    Job Application Mode evaluates your resume for:
                    - Technical skill alignment with job requirements
                    - Professional experience relevance
                    - ATS compatibility and formatting
                    - Quantifiable achievements and impact metrics
                    - India-specific technical advantages
                    """;
            case HACKATHON -> """
                    Hackathon Mode evaluates your resume for:
                    - Innovation and creativity in projects
                    - Social impact and problem-solving approach
                    - Technical execution and implementation quality
                    - Team collaboration and presentation skills
                    - Hackathon-specific achievements and awards
                    """;
            case STARTUP_INTERNSHIP -> """
                    Startup/Internship Mode evaluates your resume for:
                    - Learning potential and adaptability
                    - Hands-on project experience
                    - Technical foundation and growth mindset
                    - Initiative and self-driven projects
                    - Cultural fit for fast-paced environments
                    """;
        };
    }

    private ScoreBreakdown createDefaultScores(ResumeData resume) {
        return ScoreBreakdown.builder()
                .keywordMatch(50)
                .formatting(scoreCalculator.calculateFormattingScore(resume))
                .impactMetrics(scoreCalculator.calculateImpactMetricsScore(resume))
                .indiaRelevance(scoreCalculator.calculateIndiaRelevanceScore(resume))
                .composite(60)
                .interpretation("Fair")
                .build();
    }

    private SkillGapReport createDefaultSkillGaps(ResumeData resume) {
        return SkillGapReport.builder()
                .existingSkills(java.util.List.of())
                .missingSkills(java.util.List.of())
                .indiaSpecificWins(java.util.List.of())
                .build();
    }
}
