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
public class SkillGapReport {
    private List<ExistingSkill> existingSkills;
    private List<MissingSkill> missingSkills;
    private List<IndiaSpecificWin> indiaSpecificWins;
}
