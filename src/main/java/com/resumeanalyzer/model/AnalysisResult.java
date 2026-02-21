package com.resumeanalyzer.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnalysisResult {
    private String analysisId;
    private String resumeId;
    private String jobId;
    private AnalysisMode mode;
    private Instant timestamp;
    private ScoreBreakdown scores;
    private SkillGapReport skillGaps;
    private FeedbackReport feedback;
    private GrowthRoadmap roadmap;
    private ResourceList resources;
}
