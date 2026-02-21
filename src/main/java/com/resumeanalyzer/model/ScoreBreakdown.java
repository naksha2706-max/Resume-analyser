package com.resumeanalyzer.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScoreBreakdown {
    private Integer keywordMatch;
    private Integer formatting;
    private Integer impactMetrics;
    private Integer indiaRelevance;
    private Integer composite;
    private String interpretation;
    private List<ScoreFlag> flags;
}
