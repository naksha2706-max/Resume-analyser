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
public class ResourceList {
    private String skill;
    private List<YouTubeChannel> youtubeChannels;
    private List<CertificationResource> certifications;
    private List<ProjectIdea> projectIdeas;
    private List<Documentation> documentation;
}
