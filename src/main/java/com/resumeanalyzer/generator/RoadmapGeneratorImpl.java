package com.resumeanalyzer.generator;

import com.resumeanalyzer.model.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Component
public class RoadmapGeneratorImpl implements RoadmapGenerator {

    @Override
    public GrowthRoadmap generateRoadmap(AnalysisResult analysis, SkillGapReport skillGaps, ScoreBreakdown scores) {
        List<RoadmapItem> shortTerm = generateShortTermItems(scores);
        List<RoadmapItem> mediumTerm = generateMediumTermItems(skillGaps);
        List<RoadmapItem> longTerm = generateLongTermItems(skillGaps);
        
        return GrowthRoadmap.builder()
                .shortTerm(shortTerm)
                .mediumTerm(mediumTerm)
                .longTerm(longTerm)
                .build();
    }

    private List<RoadmapItem> generateShortTermItems(ScoreBreakdown scores) {
        List<RoadmapItem> items = new ArrayList<>();
        int priority = 1;
        
        if (scores.getFormatting() < 70) {
            items.add(RoadmapItem.builder()
                    .task("Restructure resume with clear sections: Contact, Education, Experience, Skills, Projects")
                    .timeEstimate("2-3 hours")
                    .impact("Improve formatting score by 15-20 points")
                    .priority(priority++)
                    .build());
        }
        
        if (scores.getImpactMetrics() < 60) {
            items.add(RoadmapItem.builder()
                    .task("Add quantifiable metrics to top 3 achievements (numbers, percentages, outcomes)")
                    .timeEstimate("1-2 hours")
                    .impact("Improve impact metrics score by 10-15 points")
                    .priority(priority++)
                    .build());
        }
        
        if (scores.getKeywordMatch() < 60) {
            items.add(RoadmapItem.builder()
                    .task("Update skills section with keywords from target job descriptions")
                    .timeEstimate("1 hour")
                    .impact("Improve keyword match score by 10-20 points")
                    .priority(priority++)
                    .build());
        }
        
        return items;
    }

    private List<RoadmapItem> generateMediumTermItems(SkillGapReport skillGaps) {
        List<RoadmapItem> items = new ArrayList<>();
        int priority = 1;
        
        List<MissingSkill> highPrioritySkills = skillGaps.getMissingSkills().stream()
                .filter(s -> "High".equals(s.getPriority()))
                .limit(3)
                .toList();
        
        for (MissingSkill skill : highPrioritySkills) {
            items.add(RoadmapItem.builder()
                    .task(String.format("Complete online course/certification for %s", skill.getSkill()))
                    .timeEstimate("3-4 weeks")
                    .impact("Add critical required skill to resume")
                    .priority(priority++)
                    .build());
        }
        
        return items;
    }

    private List<RoadmapItem> generateLongTermItems(SkillGapReport skillGaps) {
        List<RoadmapItem> items = new ArrayList<>();
        int priority = 1;
        
        List<MissingSkill> topSkills = skillGaps.getMissingSkills().stream()
                .limit(2)
                .toList();
        
        for (MissingSkill skill : topSkills) {
            items.add(RoadmapItem.builder()
                    .task(String.format("Build portfolio project demonstrating %s proficiency", skill.getSkill()))
                    .timeEstimate("5-6 weeks")
                    .impact("Demonstrate practical skill application")
                    .priority(priority++)
                    .build());
        }
        
        if (skillGaps.getIndiaSpecificWins().isEmpty()) {
            items.add(RoadmapItem.builder()
                    .task("Build project using India Tech Stack (UPI payment integration or ONDC API)")
                    .timeEstimate("4-5 weeks")
                    .impact("Gain competitive advantage in Indian tech market")
                    .priority(priority++)
                    .build());
        }
        
        return items;
    }
}
