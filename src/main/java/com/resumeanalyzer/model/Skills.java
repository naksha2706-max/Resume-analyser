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
public class Skills {
    private List<String> programmingLanguages;
    private List<String> frameworks;
    private List<String> tools;
    private List<String> softSkills;
}
