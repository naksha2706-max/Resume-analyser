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
public class JobRequirements {
    private String jobId;
    private String title;
    private String company;
    private List<String> requiredSkills;
    private List<String> preferredSkills;
    private Integer experienceMin;
    private Integer experienceMax;
    private List<String> educationRequirements;
    private List<String> domainKnowledge;
    private List<String> softSkills;
    private String rawText;
}
