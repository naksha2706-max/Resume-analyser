package com.resumeanalyzer.scorer;

import com.resumeanalyzer.model.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Slf4j
@Component
public class ScoreCalculatorImpl implements ScoreCalculator {

    private static final double KEYWORD_WEIGHT = 0.35;
    private static final double FORMATTING_WEIGHT = 0.25;
    private static final double IMPACT_WEIGHT = 0.25;
    private static final double INDIA_RELEVANCE_WEIGHT = 0.15;
    
    private static final int LOW_SCORE_THRESHOLD = 60;
    
    private static final Set<String> INDIA_TECH_STACK = Set.of(
        "upi", "ondc", "digilocker", "aadhaar", "dpi", "bhim", "rupay",
        "npci", "gstn", "cowin", "umang", "bharat", "india stack"
    );

    @Override
    public ScoreBreakdown calculateScores(ResumeData resume, JobRequirements jobRequirements) {
        int keywordMatch = calculateKeywordMatchScore(resume, jobRequirements);
        int formatting = calculateFormattingScore(resume);
        int impactMetrics = calculateImpactMetricsScore(resume);
        int indiaRelevance = calculateIndiaRelevanceScore(resume);
        
        int composite = calculateCompositeScore(keywordMatch, formatting, impactMetrics, indiaRelevance);
        String interpretation = interpretScore(composite);
        List<ScoreFlag> flags = generateFlags(keywordMatch, formatting, impactMetrics, indiaRelevance);
        
        return ScoreBreakdown.builder()
                .keywordMatch(keywordMatch)
                .formatting(formatting)
                .impactMetrics(impactMetrics)
                .indiaRelevance(indiaRelevance)
                .composite(composite)
                .interpretation(interpretation)
                .flags(flags)
                .build();
    }

    @Override
    public int calculateKeywordMatchScore(ResumeData resume, JobRequirements jobRequirements) {
        if (jobRequirements == null || resume == null) {
            return 0;
        }
        
        Set<String> requiredSkills = normalizeSkills(jobRequirements.getRequiredSkills());
        Set<String> preferredSkills = normalizeSkills(jobRequirements.getPreferredSkills());
        Set<String> resumeSkills = extractAllSkillsFromResume(resume);
        
        if (requiredSkills.isEmpty() && preferredSkills.isEmpty()) {
            return 50; // Neutral score when no requirements specified
        }
        
        // Calculate matches
        long requiredMatches = requiredSkills.stream()
                .filter(resumeSkills::contains)
                .count();
        
        long preferredMatches = preferredSkills.stream()
                .filter(resumeSkills::contains)
                .count();
        
        // Weight required skills more heavily (70%) than preferred (30%)
        double requiredScore = requiredSkills.isEmpty() ? 100 : 
                (requiredMatches * 100.0 / requiredSkills.size());
        double preferredScore = preferredSkills.isEmpty() ? 100 : 
                (preferredMatches * 100.0 / preferredSkills.size());
        
        int score = (int) Math.round(requiredScore * 0.7 + preferredScore * 0.3);
        return Math.min(100, Math.max(0, score));
    }

    @Override
    public int calculateFormattingScore(ResumeData resume) {
        if (resume == null) {
            return 0;
        }
        
        int score = 100;
        
        // Check contact information
        if (resume.getContact() == null || 
            resume.getContact().getName() == null || 
            resume.getContact().getEmail() == null) {
            score -= 20;
        }
        
        // Check education section
        if (resume.getEducation() == null || resume.getEducation().isEmpty()) {
            score -= 15;
        }
        
        // Check experience or projects (at least one should be present)
        boolean hasExperience = resume.getExperience() != null && !resume.getExperience().isEmpty();
        boolean hasProjects = resume.getProjects() != null && !resume.getProjects().isEmpty();
        if (!hasExperience && !hasProjects) {
            score -= 25;
        }
        
        // Check skills section
        if (resume.getSkills() == null || isSkillsSectionEmpty(resume.getSkills())) {
            score -= 20;
        }
        
        // Bonus for having all sections
        if (hasExperience && hasProjects && resume.getCertifications() != null && 
            !resume.getCertifications().isEmpty()) {
            score += 10;
        }
        
        return Math.min(100, Math.max(0, score));
    }

    @Override
    public int calculateImpactMetricsScore(ResumeData resume) {
        if (resume == null) {
            return 0;
        }
        
        int metricsCount = 0;
        int totalItems = 0;
        
        // Check experience achievements for quantifiable metrics
        if (resume.getExperience() != null) {
            for (Experience exp : resume.getExperience()) {
                totalItems++;
                if (exp.getAchievements() != null) {
                    for (String achievement : exp.getAchievements()) {
                        if (containsQuantifiableMetric(achievement)) {
                            metricsCount++;
                            break; // Count once per experience
                        }
                    }
                }
            }
        }
        
        // Check project descriptions for metrics
        if (resume.getProjects() != null) {
            for (Project project : resume.getProjects()) {
                totalItems++;
                if (project.getDescription() != null && 
                    containsQuantifiableMetric(project.getDescription())) {
                    metricsCount++;
                }
            }
        }
        
        if (totalItems == 0) {
            return 30; // Low score if no experience or projects
        }
        
        // Calculate percentage of items with metrics
        double percentage = (metricsCount * 100.0) / totalItems;
        
        // Scale to 0-100 range (having metrics in 50% of items = 75 score)
        int score = (int) Math.round(percentage * 1.5);
        return Math.min(100, Math.max(0, score));
    }

    @Override
    public int calculateIndiaRelevanceScore(ResumeData resume) {
        if (resume == null) {
            return 0;
        }
        
        int relevancePoints = 0;
        
        // Check skills for India tech stack
        Set<String> allSkills = extractAllSkillsFromResume(resume);
        for (String skill : allSkills) {
            if (INDIA_TECH_STACK.contains(skill.toLowerCase())) {
                relevancePoints += 20;
            }
        }
        
        // Check project descriptions and titles
        if (resume.getProjects() != null) {
            for (Project project : resume.getProjects()) {
                String projectText = (project.getTitle() + " " + project.getDescription()).toLowerCase();
                for (String indiaTech : INDIA_TECH_STACK) {
                    if (projectText.contains(indiaTech)) {
                        relevancePoints += 15;
                        break;
                    }
                }
            }
        }
        
        // Check experience descriptions
        if (resume.getExperience() != null) {
            for (Experience exp : resume.getExperience()) {
                String expText = (exp.getDescription() != null ? exp.getDescription() : "").toLowerCase();
                for (String indiaTech : INDIA_TECH_STACK) {
                    if (expText.contains(indiaTech)) {
                        relevancePoints += 10;
                        break;
                    }
                }
            }
        }
        
        // Check for Indian institutions
        if (resume.getEducation() != null) {
            for (Education edu : resume.getEducation()) {
                String institution = edu.getInstitution().toLowerCase();
                if (institution.contains("iit") || institution.contains("nit") || 
                    institution.contains("iiit") || institution.contains("bits")) {
                    relevancePoints += 10;
                    break;
                }
            }
        }
        
        return Math.min(100, relevancePoints);
    }

    private int calculateCompositeScore(int keywordMatch, int formatting, 
                                       int impactMetrics, int indiaRelevance) {
        double composite = keywordMatch * KEYWORD_WEIGHT +
                          formatting * FORMATTING_WEIGHT +
                          impactMetrics * IMPACT_WEIGHT +
                          indiaRelevance * INDIA_RELEVANCE_WEIGHT;
        
        return (int) Math.round(composite);
    }

    private String interpretScore(int composite) {
        if (composite >= 80) {
            return "Excellent";
        } else if (composite >= 70) {
            return "Good";
        } else if (composite >= 60) {
            return "Fair";
        } else {
            return "Needs Improvement";
        }
    }

    private List<ScoreFlag> generateFlags(int keywordMatch, int formatting, 
                                         int impactMetrics, int indiaRelevance) {
        List<ScoreFlag> flags = new ArrayList<>();
        
        if (keywordMatch < LOW_SCORE_THRESHOLD) {
            flags.add(ScoreFlag.builder()
                    .category("keyword_match")
                    .message("Low keyword match score - add more relevant skills from job description")
                    .severity("high")
                    .build());
        }
        
        if (formatting < LOW_SCORE_THRESHOLD) {
            flags.add(ScoreFlag.builder()
                    .category("formatting")
                    .message("Resume structure needs improvement - ensure all sections are present")
                    .severity("high")
                    .build());
        }
        
        if (impactMetrics < LOW_SCORE_THRESHOLD) {
            flags.add(ScoreFlag.builder()
                    .category("impact_metrics")
                    .message("Add quantifiable achievements (numbers, percentages, metrics)")
                    .severity("medium")
                    .build());
        }
        
        if (indiaRelevance < 30) {
            flags.add(ScoreFlag.builder()
                    .category("india_relevance")
                    .message("Consider highlighting India-specific technical experience (UPI, ONDC, etc.)")
                    .severity("low")
                    .build());
        }
        
        return flags;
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

    private boolean isSkillsSectionEmpty(Skills skills) {
        return (skills.getProgrammingLanguages() == null || skills.getProgrammingLanguages().isEmpty()) &&
               (skills.getFrameworks() == null || skills.getFrameworks().isEmpty()) &&
               (skills.getTools() == null || skills.getTools().isEmpty());
    }

    private boolean containsQuantifiableMetric(String text) {
        if (text == null) {
            return false;
        }
        
        // Patterns for numbers, percentages, time periods, etc.
        Pattern[] patterns = {
            Pattern.compile("\\d+%"),                    // Percentages: 50%
            Pattern.compile("\\d+[kKmMbB]\\+?"),        // Large numbers: 10k, 5M
            Pattern.compile("\\d+x"),                    // Multipliers: 2x, 10x
            Pattern.compile("\\d+\\s*(users|customers|clients)"), // User counts
            Pattern.compile("\\$\\d+"),                  // Dollar amounts
            Pattern.compile("₹\\d+"),                    // Rupee amounts
            Pattern.compile("\\d+\\s*(hours?|days?|weeks?|months?)"), // Time periods
        };
        
        for (Pattern pattern : patterns) {
            Matcher matcher = pattern.matcher(text);
            if (matcher.find()) {
                return true;
            }
        }
        
        return false;
    }
}
