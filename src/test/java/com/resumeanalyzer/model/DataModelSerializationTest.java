package com.resumeanalyzer.model;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DataModelSerializationTest {

    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
    }

    @Test
    void testResumeDataSerialization() throws Exception {
        // Create sample resume data
        Contact contact = Contact.builder()
                .name("John Doe")
                .email("john@example.com")
                .phone("+91-9876543210")
                .linkedIn("linkedin.com/in/johndoe")
                .build();

        Education education = Education.builder()
                .institution("IIT Delhi")
                .degree("B.Tech")
                .field("Computer Science")
                .graduationYear(2024)
                .gpa(8.5)
                .build();

        Skills skills = Skills.builder()
                .programmingLanguages(Arrays.asList("Java", "Python"))
                .frameworks(Arrays.asList("Spring Boot", "React"))
                .tools(Arrays.asList("Git", "Docker"))
                .softSkills(Arrays.asList("Communication", "Leadership"))
                .build();

        ResumeData resumeData = ResumeData.builder()
                .resumeId("resume-123")
                .userId("user-456")
                .uploadedAt(Instant.now())
                .contact(contact)
                .education(List.of(education))
                .skills(skills)
                .rawText("Sample resume text")
                .build();

        // Serialize to JSON
        String json = objectMapper.writeValueAsString(resumeData);
        assertNotNull(json);
        assertTrue(json.contains("John Doe"));
        assertTrue(json.contains("IIT Delhi"));

        // Deserialize back to object
        ResumeData deserialized = objectMapper.readValue(json, ResumeData.class);
        assertNotNull(deserialized);
        assertEquals("John Doe", deserialized.getContact().getName());
        assertEquals("IIT Delhi", deserialized.getEducation().get(0).getInstitution());
        assertEquals(2, deserialized.getSkills().getProgrammingLanguages().size());
    }

    @Test
    void testJobRequirementsSerialization() throws Exception {
        JobRequirements jobReq = JobRequirements.builder()
                .jobId("job-789")
                .title("Software Engineer")
                .company("Tech Corp")
                .requiredSkills(Arrays.asList("Java", "Spring Boot", "SQL"))
                .preferredSkills(Arrays.asList("Docker", "Kubernetes"))
                .experienceMin(2)
                .experienceMax(5)
                .rawText("Sample job description")
                .build();

        // Serialize
        String json = objectMapper.writeValueAsString(jobReq);
        assertNotNull(json);

        // Deserialize
        JobRequirements deserialized = objectMapper.readValue(json, JobRequirements.class);
        assertEquals("Software Engineer", deserialized.getTitle());
        assertEquals(3, deserialized.getRequiredSkills().size());
    }

    @Test
    void testScoreBreakdownSerialization() throws Exception {
        ScoreFlag flag = ScoreFlag.builder()
                .category("keyword_match")
                .message("Low keyword match score")
                .severity("high")
                .build();

        ScoreBreakdown scores = ScoreBreakdown.builder()
                .keywordMatch(65)
                .formatting(80)
                .impactMetrics(55)
                .indiaRelevance(70)
                .composite(68)
                .interpretation("Needs Improvement")
                .flags(List.of(flag))
                .build();

        // Serialize
        String json = objectMapper.writeValueAsString(scores);
        assertNotNull(json);

        // Deserialize
        ScoreBreakdown deserialized = objectMapper.readValue(json, ScoreBreakdown.class);
        assertEquals(65, deserialized.getKeywordMatch());
        assertEquals("Needs Improvement", deserialized.getInterpretation());
        assertEquals(1, deserialized.getFlags().size());
    }

    @Test
    void testAnalysisResultSerialization() throws Exception {
        ScoreBreakdown scores = ScoreBreakdown.builder()
                .keywordMatch(75)
                .formatting(85)
                .impactMetrics(70)
                .indiaRelevance(80)
                .composite(77)
                .interpretation("Good")
                .build();

        SkillGapReport skillGaps = SkillGapReport.builder()
                .existingSkills(List.of())
                .missingSkills(List.of())
                .indiaSpecificWins(List.of())
                .build();

        FeedbackReport feedback = FeedbackReport.builder()
                .overallImpression("Strong technical background")
                .strengths(Arrays.asList("Good project experience"))
                .weaknesses(Arrays.asList("Limited hackathon participation"))
                .recommendations(Arrays.asList("Add more quantifiable metrics"))
                .tone("constructive")
                .build();

        AnalysisResult result = AnalysisResult.builder()
                .analysisId("analysis-001")
                .resumeId("resume-123")
                .jobId("job-789")
                .mode(AnalysisMode.JOB_APPLICATION)
                .timestamp(Instant.now())
                .scores(scores)
                .skillGaps(skillGaps)
                .feedback(feedback)
                .build();

        // Serialize
        String json = objectMapper.writeValueAsString(result);
        assertNotNull(json);
        assertTrue(json.contains("JOB_APPLICATION"));

        // Deserialize
        AnalysisResult deserialized = objectMapper.readValue(json, AnalysisResult.class);
        assertEquals(AnalysisMode.JOB_APPLICATION, deserialized.getMode());
        assertEquals(77, deserialized.getScores().getComposite());
        assertEquals("Strong technical background", deserialized.getFeedback().getOverallImpression());
    }
}
