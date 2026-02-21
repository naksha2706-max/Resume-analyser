package com.resumeanalyzer.generator;

import com.resumeanalyzer.model.MissingSkill;
import com.resumeanalyzer.model.ResourceList;

import java.util.List;

public interface ResourceRecommender {
    ResourceList recommendResources(List<MissingSkill> missingSkills);
    ResourceList recommendResourcesForSkill(String skill);
}
