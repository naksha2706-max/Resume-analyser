package com.resumeanalyzer.analyzer;

import com.resumeanalyzer.model.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Component
public class SkillGapAnalyzerImpl implements SkillGapAnalyzer {

    private static final Set<String> INDIA_TECH_STACK = Set.of(
        "upi", "ondc", "digilocker", "aadhaar", "dpi", "bhim", "rupay",
        "npci", "gstn", "cowin", "umang", "bharat qr", "india stack",
        "fastag", "e-rupi", "account aggregator"
    );
    
    private static final Map<String, String> INDIA_TECH_DESCRIPTIONS = Map.ofEntries(
        Map.entry("upi", "Unified Payments Interface - India's instant payment system"),
        Map.entry("ondc", "Open Network for Digital Commerce - India's e-commerce protocol"),
        Map.entry("digilocker", "Digital document storage system by Government of India"),
        Map.entry("aadhaar", "India's biometric identification system"),
        Map.entry("dpi", "Digital Public Infrastructure - India's digital backbone"),
        Map.entry("npci", "National Payments Corporation of India"),
        Map.entry("gstn", "Goods and Services Tax Network"),
        Map.entry("india stack", "Collection of APIs for digital identity and payments")
    );

    @Override
    public SkillGapReport analyzeSkillGaps(ResumeData resume, JobRequirements jobRequirements) {
        Set<String> resumeSkills = extractAllSkillsFromResume(resume);
        Set<String> requiredSkills = normalizeSkills(jobRequirements.getRequiredSkills());
        Set<String> preferredSkills = normalizeSkills(jobRequirements.getPreferredSkills());
        Set<String> allJobSkills = new HashSet<>();
        allJobSkills.addAll(requiredSkills);
        allJobSkills.addAll(preferredSkills);
        
        // Identify existing skills
        List<ExistingSkill> existingSkills = identifyExistingSkills(resumeSkills, allJobSkills, 
                                                                     requiredSkills, preferredSkills);
        
        // Identify missing skills
        List<MissingSkill> missingSkills = identifyMissingSkills(resumeSkills, requiredSkills, preferredSkills);
        
        // Identify India-specific wins
        List<IndiaSpecificWin> indiaWins = identifyIndiaSpecificWins(resume);
        
        return SkillGapReport.builder()
                .existingSkills(existingSkills)
                .missingSkills(missingSkills)
                .indiaSpecificWins(indiaWins)
                .build();
    }

    private List<ExistingSkill> identifyExistingSkills(Set<String> resumeSkills, 
                                                       Set<String> allJobSkills,
                                                       Set<String> requiredSkills,
                                                       Set<String> preferredSkills) {
        List<ExistingSkill> existing = new ArrayList<>();
        
        for (String skill : resumeSkills) {
            if (allJobSkills.contains(skill)) {
                List<String> matchedReqs = new ArrayList<>();
                
                if (requiredSkills.contains(skill)) {
                    matchedReqs.add("Required");
                }
                if (preferredSkills.contains(skill)) {
                    matchedReqs.add("Preferred");
                }
                
                existing.add(ExistingSkill.builder()
                        .skill(skill)
                        .category(categorizeSkill(skill))
                        .matchedRequirements(matchedReqs)
                        .build());
            }
        }
        
        return existing;
    }

    private List<MissingSkill> identifyMissingSkills(Set<String> resumeSkills,
                                                     Set<String> requiredSkills,
                                                     Set<String> preferredSkills) {
        List<MissingSkill> missing = new ArrayList<>();
        
        // Check required skills
        for (String skill : requiredSkills) {
            if (!resumeSkills.contains(skill)) {
                missing.add(MissingSkill.builder()
                        .skill(skill)
                        .category(categorizeSkill(skill))
                        .priority("High")
                        .requiredBy(List.of("Job Requirements (Required)"))
                        .build());
            }
        }
        
        // Check preferred skills
        for (String skill : preferredSkills) {
            if (!resumeSkills.contains(skill) && !requiredSkills.contains(skill)) {
                missing.add(MissingSkill.builder()
                        .skill(skill)
                        .category(categorizeSkill(skill))
                        .priority("Medium")
                        .requiredBy(List.of("Job Requirements (Preferred)"))
                        .build());
            }
        }
        
        // Sort by priority
        missing.sort((a, b) -> {
            if (a.getPriority().equals(b.getPriority())) {
                return a.getSkill().compareTo(b.getSkill());
            }
            return a.getPriority().equals("High") ? -1 : 1;
        });
        
        return missing;
    }

    private List<IndiaSpecificWin> identifyIndiaSpecificWins(ResumeData resume) {
        List<IndiaSpecificWin> wins = new ArrayList<>();
        Set<String> foundTech = new HashSet<>();
        
        // Check skills
        Set<String> resumeSkills = extractAllSkillsFromResume(resume);
        for (String skill : resumeSkills) {
            if (INDIA_TECH_STACK.contains(skill.toLowerCase())) {
                foundTech.add(skill.toLowerCase());
            }
        }
        
        // Check projects
        if (resume.getProjects() != null) {
            for (Project project : resume.getProjects()) {
                String projectText = (project.getTitle() + " " + project.getDescription()).toLowerCase();
                for (String indiaTech : INDIA_TECH_STACK) {
                    if (projectText.contains(indiaTech) && !foundTech.contains(indiaTech)) {
                        foundTech.add(indiaTech);
                    }
                }
            }
        }
        
        // Check experience
        if (resume.getExperience() != null) {
            for (Experience exp : resume.getExperience()) {
                String expText = ((exp.getDescription() != null ? exp.getDescription() : "") + " " +
                                 (exp.getRole() != null ? exp.getRole() : "")).toLowerCase();
                for (String indiaTech : INDIA_TECH_STACK) {
                    if (expText.contains(indiaTech) && !foundTech.contains(indiaTech)) {
                        foundTech.add(indiaTech);
                    }
                }
            }
        }
        
        // Create wins for found technologies
        for (String tech : foundTech) {
            String description = INDIA_TECH_DESCRIPTIONS.getOrDefault(tech, 
                    "India-specific technology experience");
            
            wins.add(IndiaSpecificWin.builder()
                    .technology(tech.toUpperCase())
                    .description(description)
                    .competitiveAdvantage(generateCompetitiveAdvantage(tech))
                    .build());
        }
        
        return wins;
    }

    private String generateCompetitiveAdvantage(String tech) {
        return switch (tech.toLowerCase()) {
            case "upi" -> "Highly valued in Indian fintech and payment companies";
            case "ondc" -> "Emerging technology with high demand in e-commerce sector";
            case "digilocker" -> "Relevant for govtech and digital identity solutions";
            case "aadhaar" -> "Critical for KYC and identity verification systems";
            case "dpi" -> "Strategic advantage for India-focused digital infrastructure roles";
            case "npci" -> "Direct experience with India's payment infrastructure";
            case "gstn" -> "Valuable for tax-tech and compliance automation roles";
            default -> "Demonstrates understanding of India's digital ecosystem";
        };
    }

    private Set<String> extractAllSkillsFromResume(ResumeData resume) {
        Set<String> allSkills = new HashSet<>();
        
        if (resume.getSkills() != null) {
            Skills skills = resume.getSkills();
            allSkills.addAll(normalizeSkills(skills.getProgrammingLanguages()));
            allSkills.addAll(normalizeSkills(skills.getFrameworks()));
            allSkills.addAll(normalizeSkills(skills.getTools()));
        }
        
        // Also extract from project technologies
        if (resume.getProjects() != null) {
            for (Project project : resume.getProjects()) {
                if (project.getTechnologies() != null) {
                    allSkills.addAll(normalizeSkills(project.getTechnologies()));
                }
            }
        }
        
        return allSkills;
    }

    private Set<String> normalizeSkills(List<String> skills) {
        if (skills == null) {
            return Collections.emptySet();
        }
        
        return skills.stream()
                .filter(Objects::nonNull)
                .map(String::toLowerCase)
                .map(String::trim)
                .collect(Collectors.toSet());
    }

    private String categorizeSkill(String skill) {
        String lower = skill.toLowerCase();
        
        // Programming languages
        if (lower.matches(".*(java|python|javascript|typescript|c\\+\\+|c#|go|rust|kotlin|swift|ruby|php).*")) {
            return "Programming Language";
        }
        
        // Frameworks
        if (lower.matches(".*(spring|react|angular|vue|django|flask|express|nextjs|nestjs).*")) {
            return "Framework";
        }
        
        // Databases
        if (lower.matches(".*(sql|mysql|postgresql|mongodb|redis|cassandra|dynamodb).*")) {
            return "Database";
        }
        
        // Cloud/DevOps
        if (lower.matches(".*(aws|azure|gcp|docker|kubernetes|jenkins|terraform|ansible).*")) {
            return "Cloud/DevOps";
        }
        
        // Tools
        if (lower.matches(".*(git|jira|postman|figma|vscode).*")) {
            return "Tool";
        }
        
        return "Technical Skill";
    }
}
