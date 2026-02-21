package com.resumeanalyzer.generator;

import com.resumeanalyzer.model.AnalysisResult;
import com.resumeanalyzer.model.GrowthRoadmap;
import com.resumeanalyzer.model.ScoreBreakdown;
import com.resumeanalyzer.model.SkillGapReport;

public interface RoadmapGenerator {
    GrowthRoadmap generateRoadmap(AnalysisResult analysis, SkillGapReport skillGaps, ScoreBreakdown scores);
}
