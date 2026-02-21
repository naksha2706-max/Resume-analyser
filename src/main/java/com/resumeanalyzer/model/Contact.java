package com.resumeanalyzer.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.Email;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Contact {
    private String name;
    
    @Email
    private String email;
    
    private String phone;
    
    @JsonProperty("linkedin")
    private String linkedIn;
}
