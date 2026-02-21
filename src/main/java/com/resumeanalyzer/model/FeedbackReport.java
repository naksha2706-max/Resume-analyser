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
public class FeedbackReport {
    private String overallImpression;
    private List<String> strengths;
    private List<String> weaknesses;
    private List<String> recommendations;
    private List<String> indiaMarketObservations;
    private String tone;
}
