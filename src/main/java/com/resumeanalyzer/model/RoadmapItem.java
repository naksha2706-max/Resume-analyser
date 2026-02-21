package com.resumeanalyzer.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoadmapItem {
    private String task;
    private String timeEstimate;
    private String impact;
    private Integer priority;
}
