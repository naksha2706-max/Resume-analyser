package com.resumeanalyzer.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResumeData {
    private String resumeId;
    private String userId;
    private Instant uploadedAt;
    private Contact contact;
    private List<Education> education;
    private List<Experience> experience;
    private Skills skills;
    private List<Project> projects;
    private List<Certification> certifications;
    private String rawText;
}
