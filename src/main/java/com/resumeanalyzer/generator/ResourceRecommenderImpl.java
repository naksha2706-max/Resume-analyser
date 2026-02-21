package com.resumeanalyzer.generator;

import com.resumeanalyzer.model.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.*;

@Slf4j
@Component
public class ResourceRecommenderImpl implements ResourceRecommender {

    private static final Map<String, List<YouTubeChannel>> YOUTUBE_RESOURCES = new HashMap<>();
    private static final Map<String, List<CertificationResource>> CERT_RESOURCES = new HashMap<>();
    private static final Map<String, List<ProjectIdea>> PROJECT_IDEAS = new HashMap<>();
    
    static {
        // Java resources
        YOUTUBE_RESOURCES.put("java", List.of(
            YouTubeChannel.builder().name("Programming with Mosh").url("https://youtube.com/@programmingwithmosh").description("Java tutorials").build()
        ));
        CERT_RESOURCES.put("java", List.of(
            CertificationResource.builder().name("Java Programming").provider("Coursera").url("https://coursera.org").cost("Free").duration("4 weeks").build()
        ));
        PROJECT_IDEAS.put("java", List.of(
            ProjectIdea.builder().title("REST API with Spring Boot").description("Build a complete REST API").difficulty("Intermediate").technologies(List.of("Java", "Spring Boot")).build()
        ));
        
        // Python resources
        YOUTUBE_RESOURCES.put("python", List.of(
            YouTubeChannel.builder().name("Corey Schafer").url("https://youtube.com/@coreyms").description("Python tutorials").build()
        ));
        CERT_RESOURCES.put("python", List.of(
            CertificationResource.builder().name("Python for Everybody").provider("Coursera").url("https://coursera.org").cost("Free").duration("8 weeks").build()
        ));
        
        // React resources
        YOUTUBE_RESOURCES.put("react", List.of(
            YouTubeChannel.builder().name("Traversy Media").url("https://youtube.com/@TraversyMedia").description("React tutorials").build()
        ));
        
        // UPI/India Tech Stack
        YOUTUBE_RESOURCES.put("upi", List.of(
            YouTubeChannel.builder().name("NPCI Official").url("https://youtube.com/@NPCI_BHIM").description("UPI integration guides").build()
        ));
        PROJECT_IDEAS.put("upi", List.of(
            ProjectIdea.builder().title("UPI Payment Integration").description("Integrate UPI payments using Razorpay").difficulty("Intermediate").technologies(List.of("UPI", "Razorpay API")).build()
        ));
    }

    @Override
    public ResourceList recommendResources(List<MissingSkill> missingSkills) {
        if (missingSkills == null || missingSkills.isEmpty()) {
            return ResourceList.builder().build();
        }
        
        // Recommend for the highest priority skill
        MissingSkill topSkill = missingSkills.get(0);
        return recommendResourcesForSkill(topSkill.getSkill());
    }

    @Override
    public ResourceList recommendResourcesForSkill(String skill) {
        String normalizedSkill = skill.toLowerCase().trim();
        
        return ResourceList.builder()
                .skill(skill)
                .youtubeChannels(YOUTUBE_RESOURCES.getOrDefault(normalizedSkill, getDefaultYouTube()))
                .certifications(CERT_RESOURCES.getOrDefault(normalizedSkill, getDefaultCertifications()))
                .projectIdeas(PROJECT_IDEAS.getOrDefault(normalizedSkill, getDefaultProjects(skill)))
                .documentation(getDocumentation(normalizedSkill))
                .build();
    }

    private List<YouTubeChannel> getDefaultYouTube() {
        return List.of(
            YouTubeChannel.builder().name("freeCodeCamp").url("https://youtube.com/@freecodecamp").description("Comprehensive tech tutorials").build()
        );
    }

    private List<CertificationResource> getDefaultCertifications() {
        return List.of(
            CertificationResource.builder().name("Google IT Support").provider("Coursera").url("https://coursera.org").cost("Free").duration("6 months").build()
        );
    }

    private List<ProjectIdea> getDefaultProjects(String skill) {
        return List.of(
            ProjectIdea.builder().title("Build a " + skill + " project").description("Create a practical project").difficulty("Beginner").technologies(List.of(skill)).build()
        );
    }

    private List<Documentation> getDocumentation(String skill) {
        return switch (skill) {
            case "java" -> List.of(Documentation.builder().title("Java Docs").url("https://docs.oracle.com/javase/").type("Official").build());
            case "python" -> List.of(Documentation.builder().title("Python Docs").url("https://docs.python.org/").type("Official").build());
            case "react" -> List.of(Documentation.builder().title("React Docs").url("https://react.dev/").type("Official").build());
            case "upi" -> List.of(Documentation.builder().title("NPCI UPI Docs").url("https://www.npci.org.in/what-we-do/upi").type("Official").build());
            default -> List.of(Documentation.builder().title("MDN Web Docs").url("https://developer.mozilla.org/").type("General").build());
        };
    }
}
