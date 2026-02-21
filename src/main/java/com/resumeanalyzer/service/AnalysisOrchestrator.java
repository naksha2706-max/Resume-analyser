package com.resumeanalyzer.service;

import com.resumeanalyzer.analyzer.AnalysisEngine;
import com.resumeanalyzer.analyzer.SkillGapAnalyzer;
import com.resumeanalyzer.generator.FeedbackGenerator;
import com.resumeanalyzer.generator.ResourceRecommender;
import com.resumeanalyzer.generator.RoadmapGenerator;
import com.resumeanalyzer.model.*;
import com.resumeanalyzer.parser.JobDescriptionParser;
import com.resumeanalyzer.parser.ResumeParser;
import com.resumeanalyzer.scorer.ScoreCalculator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.InputStream;

@Slf4j
@Service
public class AnalysisOrchestrator {

    private final ResumeParser resumeParser;
    private final JobDescriptionParser jobDescriptionParser;
    private final AnalysisEngine analysisEngine;
    private final ScoreCalculator scoreCalculator;
    private final SkillGapAnalyzer skillGapAnalyzer;
    private final FeedbackGenerator feedbackGenerator;
    private final RoadmapGenerator roadmapGenerator;
    private final ResourceRecommender resourceRecommender;

    public AnalysisOrchestrator(ResumeParser resumeParser,
                               JobDescriptionParser jobDescriptionParser,
                               AnalysisEngine analysisEngine,
                               ScoreCalculator scoreCalculator,
                               SkillGapAnalyzer skillGapAnalyzer,
                               FeedbackGenerator feedbackGenerator,
                               RoadmapGenerator roadmapGenerator,
                               ResourceRecommender resourceRecommender) {
        this.resumeParser = resumeParser;
        this.jobDescriptionParser = jobDescriptionParser;
        this.analysisEngine = analysisEngine;
        this.scoreCalculator = scoreCalculator;
        this.skillGapAnalyzer = skillGapAnalyzer;
        this.feedbackGenerator = feedbackGenerator;
        this.roadmapGenerator = roadmapGenerator;
        this.resourceRecommender = resourceRecommender;
    }

    public AnalysisResult runAnalysis(File resumeFile, String jobDescription, AnalysisMode mode) {
        log.info("Starting analysis workflow - mode: {}", mode);
        
        // Step 1: Parse resume
        ResumeData resume = resumeParser.parseResume(resumeFile);
        log.info("Resume parsed successfully - ID: {}", resume.getResumeId());
        
        // Step 2: Parse job description (if provided)
        JobRequirements jobRequirements = null;
        if (jobDescription != null && !jobDescription.trim().isEmpty()) {
            jobRequirements = jobDescriptionParser.parseJobDescription(jobDescription);
            log.info("Job description parsed successfully - ID: {}", jobRequirements.getJobId());
        }
        
        // Step 3: Run analysis
        AnalysisResult analysis = analysisEngine.analyze(resume, jobRequirements, mode);
        
        // Step 4: Calculate scores
        ScoreBreakdown scores = jobRequirements != null ?
                scoreCalculator.calculateScores(resume, jobRequirements) :
                createDefaultScores(resume);
        analysis.setScores(scores);
        
        // Step 5: Analyze skill gaps
        SkillGapReport skillGaps = jobRequirements != null ?
                skillGapAnalyzer.analyzeSkillGaps(resume, jobRequirements) :
                createDefaultSkillGaps();
        analysis.setSkillGaps(skillGaps);
        
        // Step 6: Generate feedback
        FeedbackReport feedback = feedbackGenerator.generateFeedback(resume, analysis, mode);
        analysis.setFeedback(feedback);
        
        // Step 7: Generate roadmap
        GrowthRoadmap roadmap = roadmapGenerator.generateRoadmap(analysis, skillGaps, scores);
        analysis.setRoadmap(roadmap);
        
        // Step 8: Recommend resources
        ResourceList resources = resourceRecommender.recommendResources(skillGaps.getMissingSkills());
        analysis.setResources(resources);
        
        log.info("Analysis workflow completed - Analysis ID: {}", analysis.getAnalysisId());
        return analysis;
    }

    public AnalysisResult runAnalysis(InputStream resumeStream, String filename, 
                                     String jobDescription, AnalysisMode mode) {
        log.info("Starting analysis workflow from stream - mode: {}", mode);
        
        // Step 1: Parse resume
        ResumeData resume = resumeParser.parseResume(resumeStream, filename);
        log.info("Resume parsed successfully - ID: {}", resume.getResumeId());
        
        // Step 2: Parse job description (if provided)
        JobRequirements jobRequirements = null;
        if (jobDescription != null && !jobDescription.trim().isEmpty()) {
            jobRequirements = jobDescriptionParser.parseJobDescription(jobDescription);
            log.info("Job description parsed successfully - ID: {}", jobRequirements.getJobId());
        }
        
        // Step 3: Run analysis
        AnalysisResult analysis = analysisEngine.analyze(resume, jobRequirements, mode);
        
        // Step 4: Calculate scores
        ScoreBreakdown scores = jobRequirements != null ?
                scoreCalculator.calculateScores(resume, jobRequirements) :
                createDefaultScores(resume);
        analysis.setScores(scores);
        
        // Step 5: Analyze skill gaps
        SkillGapReport skillGaps = jobRequirements != null ?
                skillGapAnalyzer.analyzeSkillGaps(resume, jobRequirements) :
                createDefaultSkillGaps();
        analysis.setSkillGaps(skillGaps);
        
        // Step 6: Generate feedback
        FeedbackReport feedback = feedbackGenerator.generateFeedback(resume, analysis, mode);
        analysis.setFeedback(feedback);
        
        // Step 7: Generate roadmap
        GrowthRoadmap roadmap = roadmapGenerator.generateRoadmap(analysis, skillGaps, scores);
        analysis.setRoadmap(roadmap);
        
        // Step 8: Recommend resources
        ResourceList resources = resourceRecommender.recommendResources(skillGaps.getMissingSkills());
        analysis.setResources(resources);
        
        log.info("Analysis workflow completed - Analysis ID: {}", analysis.getAnalysisId());
        return analysis;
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

    private SkillGapReport createDefaultSkillGaps() {
        return SkillGapReport.builder()
                .existingSkills(java.util.List.of())
                .missingSkills(java.util.List.of())
                .indiaSpecificWins(java.util.List.of())
                .build();
    }
}
