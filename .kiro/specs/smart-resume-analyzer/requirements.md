# Requirements Document

## Introduction

The Smart Resume Analyzer is an AI-powered resume intelligence system designed specifically for Indian engineering students from Tier-2 and Tier-3 colleges. The system addresses the critical problem of high resume rejection rates (75% before human review) by providing India-specific resume analysis, ATS compatibility scoring, and actionable feedback calibrated to Indian hiring patterns and technical ecosystems.

## Glossary

- **System**: The Smart Resume Analyzer application
- **ATS**: Applicant Tracking System - software used by companies to filter resumes
- **Resume_Parser**: Component that extracts structured data from resume documents
- **Job_Description_Parser**: Component that extracts requirements from job postings
- **Analysis_Engine**: Core component that evaluates resumes against job requirements
- **Score_Calculator**: Component that computes ATS compatibility and composite scores
- **Feedback_Generator**: Component that produces recruiter-style feedback
- **Roadmap_Generator**: Component that creates personalized improvement plans
- **India_Tech_Stack**: Technologies relevant to Indian market (UPI, ONDC, DPI, DigiLocker, Aadhaar APIs)
- **Hackathon_Platform**: Indian hackathon ecosystems (Smart India Hackathon, ImpactNexus, Hack2Skill)

## Requirements

### Requirement 1: Resume Parsing and Data Extraction

**User Story:** As a student, I want to upload my resume in common formats, so that the system can analyze my qualifications without manual data entry.

#### Acceptance Criteria

1. WHEN a user uploads a PDF resume, THE Resume_Parser SHALL extract text content and structured data
2. WHEN a user uploads a DOCX resume, THE Resume_Parser SHALL extract text content and structured data
3. WHEN the resume contains contact information, THE Resume_Parser SHALL identify and extract email, phone, and LinkedIn profile
4. WHEN the resume contains education details, THE Resume_Parser SHALL extract institution names, degrees, and graduation years
5. WHEN the resume contains work experience, THE Resume_Parser SHALL extract company names, roles, and duration
6. WHEN the resume contains technical skills, THE Resume_Parser SHALL extract and categorize programming languages, frameworks, and tools
7. WHEN the resume contains project descriptions, THE Resume_Parser SHALL extract project titles, technologies used, and descriptions
8. IF the resume format is unsupported or corrupted, THEN THE System SHALL return a descriptive error message

### Requirement 2: Job Description Analysis

**User Story:** As a student, I want to paste a job description, so that the system can compare my resume against specific job requirements.

#### Acceptance Criteria

1. WHEN a user provides a job description text, THE Job_Description_Parser SHALL extract required skills and qualifications
2. WHEN a job description contains experience requirements, THE Job_Description_Parser SHALL identify minimum and preferred years
3. WHEN a job description contains technical requirements, THE Job_Description_Parser SHALL extract programming languages, frameworks, and tools
4. WHEN a job description contains domain knowledge requirements, THE Job_Description_Parser SHALL identify industry-specific expertise needed
5. WHEN a job description contains soft skills, THE Job_Description_Parser SHALL extract communication, leadership, and teamwork requirements

### Requirement 3: Three-Mode Analysis Engine

**User Story:** As a student, I want to select an analysis mode that matches my application context, so that I receive relevant feedback for my specific situation.

#### Acceptance Criteria

1. WHERE Job Application mode is selected, THE Analysis_Engine SHALL evaluate the resume against corporate hiring patterns for MAANG, startups, and service companies
2. WHERE Hackathon mode is selected, THE Analysis_Engine SHALL evaluate the resume against innovation, social impact, and technical execution criteria
3. WHERE Startup/Internship mode is selected, THE Analysis_Engine SHALL evaluate the resume against early-stage company and learning-focused criteria
4. WHEN a mode is selected, THE System SHALL display mode-specific evaluation criteria to the user
5. THE System SHALL allow users to switch between modes and re-analyze the same resume

### Requirement 4: ATS Compatibility Scoring

**User Story:** As a student, I want to understand how ATS-friendly my resume is, so that I can improve my chances of passing automated screening.

#### Acceptance Criteria

1. WHEN a resume is analyzed, THE Score_Calculator SHALL compute a keyword match score between 0-100 based on job description alignment
2. WHEN a resume is analyzed, THE Score_Calculator SHALL compute a formatting score between 0-100 based on ATS parsing compatibility
3. WHEN a resume is analyzed, THE Score_Calculator SHALL compute an impact metrics score between 0-100 based on quantifiable achievements
4. WHEN a resume is analyzed, THE Score_Calculator SHALL compute an India-market relevance score between 0-100 based on India_Tech_Stack presence
5. THE System SHALL display all four sub-scores with visual progress indicators
6. THE System SHALL provide specific recommendations for improving each sub-score
7. WHEN any sub-score is below 60, THE System SHALL flag it as requiring immediate attention

### Requirement 5: Skill Gap Analysis

**User Story:** As a student, I want to see which skills I have and which I'm missing, so that I can prioritize my learning efforts.

#### Acceptance Criteria

1. WHEN a resume is analyzed against a job description, THE Analysis_Engine SHALL identify existing skills that match job requirements
2. WHEN a resume is analyzed against a job description, THE Analysis_Engine SHALL identify missing skills from job requirements
3. WHEN a resume is analyzed, THE Analysis_Engine SHALL identify India-specific technical wins such as UPI, ONDC, DigiLocker, or Aadhaar API experience
4. THE System SHALL categorize skills into three tiers: existing skills, missing critical skills, and India-specific advantages
5. THE System SHALL display the skill gap breakdown in a visual format with clear categorization
6. WHEN India_Tech_Stack skills are present, THE System SHALL highlight them as competitive advantages

### Requirement 6: Simulated Recruiter Feedback

**User Story:** As a student, I want to receive feedback as if from a real Indian tech recruiter, so that I understand how my resume will be perceived.

#### Acceptance Criteria

1. WHEN a resume is analyzed, THE Feedback_Generator SHALL produce verbatim feedback statements from an Indian tech recruiter perspective
2. THE Feedback_Generator SHALL address resume strengths in the feedback
3. THE Feedback_Generator SHALL address resume weaknesses in the feedback
4. THE Feedback_Generator SHALL use terminology and expectations common in Indian tech hiring
5. WHEN hackathon projects are present, THE Feedback_Generator SHALL evaluate their presentation and impact articulation
6. THE System SHALL present feedback in a conversational, constructive tone

### Requirement 7: Hackathon-Specific Intelligence

**User Story:** As a hackathon participant, I want advice on how to present my hackathon achievements, so that I can leverage them effectively in job applications.

#### Acceptance Criteria

1. WHEN Hackathon mode is selected, THE Analysis_Engine SHALL evaluate projects against innovation criteria
2. WHEN Hackathon mode is selected, THE Analysis_Engine SHALL evaluate projects against social impact criteria
3. WHEN Hackathon mode is selected, THE Analysis_Engine SHALL evaluate projects against technical execution criteria
4. WHEN hackathon projects from Smart India Hackathon, ImpactNexus, or Hack2Skill are detected, THE System SHALL provide platform-specific presentation advice
5. THE System SHALL suggest how to quantify hackathon achievements with metrics
6. THE System SHALL recommend how to frame hackathon projects for corporate job applications

### Requirement 8: Personalized Growth Roadmap

**User Story:** As a student, I want a step-by-step action plan to improve my resume, so that I know exactly what to do next.

#### Acceptance Criteria

1. WHEN a resume analysis is complete, THE Roadmap_Generator SHALL create a sequenced action plan with specific steps
2. WHEN generating a roadmap, THE Roadmap_Generator SHALL assign time estimates to each action item
3. WHEN generating a roadmap, THE Roadmap_Generator SHALL prioritize actions based on impact on ATS scores
4. THE System SHALL organize roadmap items into short-term (1-2 weeks), medium-term (3-4 weeks), and long-term (5-6 weeks) categories
5. THE System SHALL provide specific, actionable steps rather than generic advice
6. WHEN India_Tech_Stack skills are missing, THE Roadmap_Generator SHALL include specific projects or learning paths to acquire them

### Requirement 9: Curated Learning Resources

**User Story:** As a student, I want recommendations for learning resources, so that I can acquire missing skills efficiently.

#### Acceptance Criteria

1. WHEN a skill gap is identified, THE System SHALL recommend relevant YouTube channels for learning
2. WHEN a skill gap is identified, THE System SHALL recommend relevant certifications from Coursera, NPTEL, or Google
3. WHEN a skill gap is identified, THE System SHALL suggest specific project ideas to demonstrate the skill
4. THE System SHALL prioritize free or low-cost resources accessible to Indian students
5. THE System SHALL provide direct links to recommended resources
6. WHEN India_Tech_Stack skills are recommended, THE System SHALL provide India-specific learning resources and documentation

### Requirement 10: Composite Resume Score

**User Story:** As a student, I want a single overall score for my resume, so that I can track my improvement over time.

#### Acceptance Criteria

1. WHEN a resume analysis is complete, THE Score_Calculator SHALL compute a composite score between 0-100
2. THE Score_Calculator SHALL weight the four ATS sub-scores appropriately to produce the composite score
3. THE System SHALL display the composite score with a visual ring indicator
4. THE System SHALL provide a score interpretation (e.g., "Needs Improvement", "Good", "Excellent")
5. THE System SHALL allow users to save and track their scores over time
6. THE System SHALL generate a shareable score report with key highlights

### Requirement 11: Resume and Job Description Persistence

**User Story:** As a student, I want to save my resume and job descriptions, so that I can re-analyze them after making improvements.

#### Acceptance Criteria

1. WHEN a user uploads a resume, THE System SHALL store the resume data for future analysis
2. WHEN a user provides a job description, THE System SHALL store the job description for future comparison
3. THE System SHALL allow users to view their analysis history
4. THE System SHALL allow users to re-run analysis on previously uploaded resumes
5. THE System SHALL allow users to compare scores across different analysis runs
6. THE System SHALL persist user data securely with appropriate access controls

### Requirement 12: Error Handling and User Guidance

**User Story:** As a student, I want clear error messages and guidance, so that I can successfully use the system even if I make mistakes.

#### Acceptance Criteria

1. IF a resume upload fails, THEN THE System SHALL display a specific error message explaining the issue
2. IF a resume is too short (less than 200 words), THEN THE System SHALL warn the user and suggest minimum content requirements
3. IF a job description is missing, THEN THE System SHALL provide generic analysis or prompt the user to add one
4. IF the resume parsing produces low-confidence results, THEN THE System SHALL notify the user and suggest manual verification
5. WHEN an error occurs during analysis, THE System SHALL log the error and display a user-friendly message
6. THE System SHALL provide help documentation and examples for first-time users
