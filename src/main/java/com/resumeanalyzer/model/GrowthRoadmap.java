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
public class GrowthRoadmap {
    private List<RoadmapItem> shortTerm;
    private List<RoadmapItem> mediumTerm;
    private List<RoadmapItem> longTerm;
}
