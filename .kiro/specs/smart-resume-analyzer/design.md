# Design Document: Smart Resume Analyzer

## Overview

The Smart Resume Analyzer is a web-based application that provides AI-powered resume analysis specifically calibrated for the Indian job market. The system uses Claude as the reasoning backbone to parse resumes and job descriptions, evaluate ATS compatibility, identify skill gaps, and generate actionable feedback.

The architecture follows a modular design with clear separation between parsing, analysis, scoring, and presentation layers. The system supports three distinct analysis modes (Job Application, Hackathon, Startup/Internship) and provides India-specific intelligence around technical stacks (UPI, ONDC, DPI) and hackathon ecosystems.

## Architecture

The system follows a layered architecture:

```
┌─────────────────────────────────────────────────────────┐
│                    Presentation Layer                    │
│  (Web UI, Score Visualizations, Feedback Display)       │
└─────────────────────────────────────────────────────────┘
                           ↓
┌─────────────────────────────────────────────────────────┐
│                   Application Layer                      │
│  (Analysis Orchestrator, Mode Selector, Report Gen)     │
└─────────────────────────────────────────────────────────┘
                           ↓
┌─────────────────────────────────────────────────────────┐
│                     Analysis Layer                       │
│  (Score Calculator, Skill Gap Analyzer, Feedback Gen)   │
└─────────────────────────────────────────────────────────┘
                           ↓
┌─────────────────────────────────────────────────────────┐
│                     Parsing Layer                        │
│  (Resume Parser, Job Description Parser)                │
└─────────────────────────────────────────────────────────┘
                           ↓
┌─────────────────────────────────────────────────────────┐
│                      Data Layer                          │
│  (Resume Storage, Analysis History, User Profiles)      │
└─────────────────────────────────────────────────────────┘
```

The system integrates with Claude API for natural language understanding and generation tasks, particularly for parsing unstructured text and generating human-like feedback.

## Components and Interfaces

### 1. Resume Parser

**Responsibility:** Extract structured data from resume documents (PDF, DOCX).

**Interface:**
```
parse_resume(file: File) -> ResumeData
  Input: Resume file (PDF or DOCX)
  Output: Structured resume data
  Errors: UnsupportedFormatError, CorruptedFileError, ParsingError
```

**Key Operations:**
- Extract text content from PDF/DOCX using document parsing libraries
- Use Claude API to identify and structure sections (contact, education, experience, skills, projects)
- Normalize extracted data into consistent format
- Handle various resume formats and layouts

### 2. Job Description Parser

**Responsibility:** Extract requirements and qualifications from job posting text.

**Interface:**
```
parse_job_description(text: String) -> JobRequirements
  Input: Job description text
  Output: Structured job requirements
  Errors: EmptyDescriptionError, ParsingError
```

**Key Operations:**
- Use Claude API to identify required skills, experience levels, and qualifications
- Extract technical requirements (languages, frameworks, tools)
- Identify soft skills and domain knowledge requirements
- Categorize requirements by priority (required vs. preferred)

### 3. Analysis Engine

**Responsibility:** Evaluate resumes against job requirements using mode-specific criteria.

**Interface:**
```
analyze(resume: ResumeData, job: JobRequirements, mode: AnalysisMode) -> AnalysisResult
  Input: Parsed resume, job requirements, analysis mode
  Output: Comprehensive analysis result
  Errors: InvalidModeError, InsufficientDataError
```

**Analysis Modes:**
- **Job Application Mode:** Evaluates against corporate hiring patterns (MAANG, startups, service companies)
- **Hackathon Mode:** Evaluates innovation, social impact, and technical execution
- **Startup/Internship Mode:** Evaluates learning potential and adaptability

**Key Operations:**
- Match resume skills against job requirements
- Evaluate resume formatting and structure
- Assess quantifiable achievements and impact metrics
- Identify India-specific technical advantages
- Apply mode-specific evaluation criteria

### 4. Score Calculator

**Responsibility:** Compute ATS compatibility scores and composite resume score.

**Interface:**
```
calculate_scores(resume: ResumeData, job: JobRequirements, analysis: AnalysisResult) -> ScoreBreakdown
  Input: Resume data, job requirements, analysis result
  Output: Score breakdown with sub-scores and composite score
  Errors: None (always returns valid scores)
```

**Score Components:**
- **Keyword Match Score (0-100):** Percentage of job keywords present in resume
- **Formatting Score (0-100):** ATS parsing compatibility based on structure and formatting
- **Impact Metrics Score (0-100):** Presence and quality of quantifiable achievements
- **India-Market Relevance Score (0-100):** Presence of India-specific technologies and context
- **Composite Score (0-100):** Weighted average of sub-scores

**Scoring Algorithm:**
```
composite_score = (
  keyword_match * 0.35 +
  formatting * 0.25 +
  impact_metrics * 0.25 +
  india_relevance * 0.15
)
```

### 5. Skill Gap Analyzer

**Responsibility:** Identify existing skills, missing skills, and India-specific advantages.

**Interface:**
```
analyze_skill_gaps(resume: ResumeData, job: JobRequirements) -> SkillGapReport
  Input: Resume data, job requirements
  Output: Three-tier skill categorization
  Errors: None
```

**Skill Categories:**
- **Existing Skills:** Skills present in resume that match job requirements
- **Missing Skills:** Required skills absent from resume
- **India-Specific Wins:** UPI, ONDC, DigiLocker, Aadhaar APIs, other DPI stack technologies

### 6. Feedback Generator

**Responsibility:** Generate recruiter-style feedback using Claude API.

**Interface:**
```
generate_feedback(resume: ResumeData, analysis: AnalysisResult, mode: AnalysisMode) -> FeedbackReport
  Input: Resume data, analysis result, mode
  Output: Conversational feedback from recruiter perspective
  Errors: GenerationError
```

**Feedback Structure:**
- Overall impression (2-3 sentences)
- Strengths (3-5 bullet points)
- Areas for improvement (3-5 bullet points)
- Specific recommendations (3-5 actionable items)
- India-market specific observations

### 7. Roadmap Generator

**Responsibility:** Create personalized, time-boxed action plan for resume improvement.

**Interface:**
```
generate_roadmap(analysis: AnalysisResult, skill_gaps: SkillGapReport, scores: ScoreBreakdown) -> GrowthRoadmap
  Input: Analysis result, skill gaps, scores
  Output: Sequenced action plan with timelines
  Errors: None
```

**Roadmap Structure:**
- **Short-term (1-2 weeks):** Quick wins (formatting fixes, keyword optimization)
- **Medium-term (3-4 weeks):** Skill acquisition (online courses, certifications)
- **Long-term (5-6 weeks):** Project development (portfolio projects, hackathons)

Each action item includes:
- Specific task description
- Estimated time commitment
- Expected impact on scores
- Resources needed

### 8. Resource Recommender

**Responsibility:** Suggest curated learning resources for skill gaps.

**Interface:**
```
recommend_resources(missing_skills: List<Skill>) -> ResourceList
  Input: List of missing skills
  Output: Curated learning resources
  Errors: None
```

**Resource Types:**
- YouTube channels (free video tutorials)
- Certifications (Coursera, NPTEL, Google, Microsoft)
- Project ideas (hands-on practice)
- Documentation (official docs for India Tech Stack)

**Selection Criteria:**
- Free or low-cost (accessible to Indian students)
- High-quality content (verified ratings/reviews)
- India-specific when applicable (NPTEL for academic content)

### 9. Analysis Orchestrator

**Responsibility:** Coordinate the entire analysis workflow.

**Interface:**
```
run_analysis(resume_file: File, job_description: String, mode: AnalysisMode) -> CompleteReport
  Input: Resume file, job description, analysis mode
  Output: Complete analysis report with all components
  Errors: WorkflowError (wraps underlying errors)
```

**Workflow:**
1. Parse resume using Resume Parser
2. Parse job description using Job Description Parser
3. Run analysis using Analysis Engine
4. Calculate scores using Score Calculator
5. Analyze skill gaps using Skill Gap Analyzer
6. Generate feedback using Feedback Generator
7. Generate roadmap using Roadmap Generator
8. Recommend resources using Resource Recommender
9. Assemble complete report
10. Store analysis in database

### 10. Data Storage Layer

**Responsibility:** Persist resumes, job descriptions, and analysis history.

**Interface:**
```
store_resume(user_id: String, resume: ResumeData) -> String
get_resume(resume_id: String) -> ResumeData
store_analysis(user_id: String, analysis: CompleteReport) -> String
get_analysis_history(user_id: String) -> List<AnalysisSummary>
```

**Data Models:**
- User profiles (authentication, preferences)
- Resume data (structured resume information)
- Job descriptions (stored for re-analysis)
- Analysis results (complete reports with timestamps)
- Score history (tracking improvement over time)

## Data Models

### ResumeData
```
{
  resume_id: String,
  user_id: String,
  uploaded_at: Timestamp,
  contact: {
    name: String,
    email: String,
    phone: String,
    linkedin: String
  },
  education: [{
    institution: String,
    degree: String,
    field: String,
    graduation_year: Integer,
    gpa: Float (optional)
  }],
  experience: [{
    company: String,
    role: String,
    start_date: Date,
    end_date: Date (optional),
    description: String,
    achievements: [String]
  }],
  skills: {
    programming_languages: [String],
    frameworks: [String],
    tools: [String],
    soft_skills: [String]
  },
  projects: [{
    title: String,
    description: String,
    technologies: [String],
    url: String (optional),
    hackathon: String (optional)
  }],
  certifications: [{
    name: String,
    issuer: String,
    date: Date
  }],
  raw_text: String
}
```

### JobRequirements
```
{
  job_id: String,
  title: String,
  company: String (optional),
  required_skills: [String],
  preferred_skills: [String],
  experience_min: Integer,
  experience_max: Integer (optional),
  education_requirements: [String],
  domain_knowledge: [String],
  soft_skills: [String],
  raw_text: String
}
```

### AnalysisResult
```
{
  analysis_id: String,
  resume_id: String,
  job_id: String (optional),
  mode: AnalysisMode,
  timestamp: Timestamp,
  scores: ScoreBreakdown,
  skill_gaps: SkillGapReport,
  feedback: FeedbackReport,
  roadmap: GrowthRoadmap,
  resources: ResourceList
}
```

### ScoreBreakdown
```
{
  keyword_match: Integer (0-100),
  formatting: Integer (0-100),
  impact_metrics: Integer (0-100),
  india_relevance: Integer (0-100),
  composite: Integer (0-100),
  interpretation: String,
  flags: [{
    category: String,
    message: String,
    severity: String
  }]
}
```

### SkillGapReport
```
{
  existing_skills: [{
    skill: String,
    category: String,
    matched_requirements: [String]
  }],
  missing_skills: [{
    skill: String,
    category: String,
    priority: String,
    required_by: [String]
  }],
  india_specific_wins: [{
    technology: String,
    description: String,
    competitive_advantage: String
  }]
}
```

### FeedbackReport
```
{
  overall_impression: String,
  strengths: [String],
  weaknesses: [String],
  recommendations: [String],
  india_market_observations: [String],
  tone: String
}
```

### GrowthRoadmap
```
{
  short_term: [{
    task: String,
    time_estimate: String,
    impact: String,
    priority: Integer
  }],
  medium_term: [{
    task: String,
    time_estimate: String,
    impact: String,
    priority: Integer
  }],
  long_term: [{
    task: String,
    time_estimate: String,
    impact: String,
    priority: Integer
  }]
}
```

### ResourceList
```
{
  skill: String,
  youtube_channels: [{
    name: String,
    url: String,
    description: String
  }],
  certifications: [{
    name: String,
    provider: String,
    url: String,
    cost: String,
    duration: String
  }],
  project_ideas: [{
    title: String,
    description: String,
    difficulty: String,
    technologies: [String]
  }],
  documentation: [{
    title: String,
    url: String,
    type: String
  }]
}
```


## Correctness Properties

*A property is a characteristic or behavior that should hold true across all valid executions of a system—essentially, a formal statement about what the system should do. Properties serve as the bridge between human-readable specifications and machine-verifiable correctness guarantees.*

### Property 1: Resume Parsing Completeness

*For any* valid resume document (PDF or DOCX) containing standard sections (contact, education, experience, skills, projects), parsing then accessing each section should return structured data with all expected fields populated.

**Validates: Requirements 1.1, 1.2, 1.3, 1.4, 1.5, 1.6, 1.7**

### Property 2: Resume Parsing Error Handling

*For any* corrupted or unsupported file format, the Resume_Parser should return a descriptive error rather than crashing or returning invalid data.

**Validates: Requirements 1.8**

### Property 3: Job Description Parsing Completeness

*For any* job description text containing requirements sections, parsing should extract all skill categories (technical, soft, domain) and experience requirements into structured format.

**Validates: Requirements 2.1, 2.2, 2.3, 2.4, 2.5**

### Property 4: Analysis Mode Consistency

*For any* resume and analysis mode combination, running analysis should apply mode-specific evaluation criteria and produce results that reflect the selected mode's priorities.

**Validates: Requirements 3.1, 3.2, 3.3, 3.4**

### Property 5: Mode Switching Idempotence

*For any* resume, switching to a mode, analyzing, switching to another mode, and switching back to the first mode should produce equivalent analysis results to the first analysis.

**Validates: Requirements 3.5**

### Property 6: Score Range Validity

*For any* resume analysis, all computed scores (keyword match, formatting, impact metrics, India relevance, composite) should be integers in the range [0, 100].

**Validates: Requirements 4.1, 4.2, 4.3, 4.4, 10.1**

### Property 7: Composite Score Calculation

*For any* set of four sub-scores, the composite score should equal the weighted average: (keyword_match × 0.35 + formatting × 0.25 + impact_metrics × 0.25 + india_relevance × 0.15), rounded to the nearest integer.

**Validates: Requirements 10.2**

### Property 8: Score Display Completeness

*For any* analysis result, the score display should contain all four sub-scores, the composite score, visual indicators for each, and recommendations for improvement.

**Validates: Requirements 4.5, 4.6, 10.3, 10.4**

### Property 9: Low Score Flagging

*For any* analysis result, if any sub-score is below 60, that score should be flagged as requiring immediate attention in the results.

**Validates: Requirements 4.7**

### Property 10: Skill Gap Partitioning

*For any* resume and job description pair, the union of existing skills and missing skills should equal the set of all skills mentioned in the job description, with no overlap between the two sets.

**Validates: Requirements 5.1, 5.2, 5.4**

### Property 11: India Tech Stack Detection

*For any* resume containing India-specific technologies (UPI, ONDC, DigiLocker, Aadhaar APIs, DPI stack), the analysis should identify and highlight these as competitive advantages.

**Validates: Requirements 5.3, 5.6**

### Property 12: Skill Gap Display Completeness

*For any* skill gap analysis, the display should contain all three tiers (existing skills, missing skills, India-specific wins) with clear visual categorization.

**Validates: Requirements 5.5**

### Property 13: Feedback Completeness

*For any* resume analysis, the generated feedback should contain sections for overall impression, strengths, weaknesses, and recommendations.

**Validates: Requirements 6.1, 6.2, 6.3**

### Property 14: Hackathon Project Feedback

*For any* resume containing hackathon projects, the feedback should include specific evaluation of project presentation and impact articulation.

**Validates: Requirements 6.5**

### Property 15: Hackathon Mode Evaluation Criteria

*For any* resume analyzed in Hackathon mode, the evaluation should assess innovation, social impact, and technical execution dimensions.

**Validates: Requirements 7.1, 7.2, 7.3**

### Property 16: Platform-Specific Hackathon Advice

*For any* resume containing projects from recognized hackathon platforms (Smart India Hackathon, ImpactNexus, Hack2Skill), the system should provide platform-specific presentation advice.

**Validates: Requirements 7.4**

### Property 17: Hackathon Achievement Quantification

*For any* resume with hackathon projects, the system should suggest specific metrics and framing strategies for corporate applications.

**Validates: Requirements 7.5, 7.6**

### Property 18: Roadmap Generation Completeness

*For any* completed analysis, the generated roadmap should contain action items organized into short-term (1-2 weeks), medium-term (3-4 weeks), and long-term (5-6 weeks) categories, with each item having a time estimate and impact description.

**Validates: Requirements 8.1, 8.2, 8.4**

### Property 19: Roadmap Prioritization

*For any* generated roadmap, action items within each time category should be ordered by their expected impact on ATS scores, with highest-impact items first.

**Validates: Requirements 8.3**

### Property 20: Roadmap Specificity

*For any* roadmap action item, the description should contain specific, actionable steps rather than generic advice (e.g., "Add quantifiable metrics to your top 3 projects" rather than "Improve your projects").

**Validates: Requirements 8.5**

### Property 21: India Tech Stack Roadmap Integration

*For any* analysis where India Tech Stack skills are identified as missing, the roadmap should include specific projects or learning paths to acquire those skills.

**Validates: Requirements 8.6**

### Property 22: Resource Recommendation Completeness

*For any* identified skill gap, the system should recommend at least one resource from each category: YouTube channels, certifications, and project ideas.

**Validates: Requirements 9.1, 9.2, 9.3**

### Property 23: Resource Accessibility

*For any* recommended resource, it should be either free or low-cost (under ₹5000 or $50), and all resources should include valid, accessible URLs.

**Validates: Requirements 9.4, 9.5**

### Property 24: India-Specific Resource Recommendations

*For any* India Tech Stack skill gap, the recommended resources should include India-specific documentation, tutorials, or courses (e.g., NPTEL, official government API docs).

**Validates: Requirements 9.6**

### Property 25: Score Persistence Round Trip

*For any* user and analysis result, saving the score and then retrieving the user's score history should include that score with all its components intact.

**Validates: Requirements 10.5, 11.1, 11.3**

### Property 26: Shareable Report Generation

*For any* completed analysis, generating a shareable report should produce a document containing the composite score, key highlights, and top recommendations.

**Validates: Requirements 10.6**

### Property 27: Data Persistence Round Trip

*For any* resume data and job description, storing them and then retrieving them should produce equivalent data structures.

**Validates: Requirements 11.1, 11.2**

### Property 28: Re-Analysis Consistency

*For any* stored resume and job description, running analysis twice with the same mode should produce equivalent results (same scores, same skill gaps, similar feedback).

**Validates: Requirements 11.4**

### Property 29: Score Comparison Correctness

*For any* user with multiple analysis results, comparing scores should correctly identify improvements or regressions in each score component.

**Validates: Requirements 11.5**

### Property 30: Data Access Control

*For any* two different users, user A should not be able to access user B's resumes, job descriptions, or analysis history.

**Validates: Requirements 11.6**

### Property 31: Upload Error Messaging

*For any* failed resume upload (network error, file too large, unsupported format), the system should display a specific error message describing the failure reason.

**Validates: Requirements 12.1**

### Property 32: Short Resume Warning

*For any* resume with fewer than 200 words of content, the system should display a warning and suggest minimum content requirements.

**Validates: Requirements 12.2**

### Property 33: Low Confidence Notification

*For any* resume parsing that produces low-confidence results (ambiguous sections, unclear formatting), the system should notify the user and suggest manual verification.

**Validates: Requirements 12.4**

### Property 34: Error Logging and User Messaging

*For any* error during analysis, the system should both log the error with technical details and display a user-friendly message to the user.

**Validates: Requirements 12.5**

## Error Handling

The system implements comprehensive error handling at multiple layers:

### Parsing Layer Errors

**Resume Parsing Errors:**
- **UnsupportedFormatError:** Thrown when file format is not PDF or DOCX
  - User message: "Please upload a PDF or DOCX file"
  - Recovery: Prompt user to convert file
- **CorruptedFileError:** Thrown when file cannot be read
  - User message: "The file appears to be corrupted. Please try re-saving and uploading again"
  - Recovery: Request new file upload
- **ParsingError:** Thrown when text extraction fails
  - User message: "We couldn't read your resume. Please ensure it's not password-protected or image-based"
  - Recovery: Suggest OCR or manual entry

**Job Description Parsing Errors:**
- **EmptyDescriptionError:** Thrown when job description is empty or too short
  - User message: "Please provide a job description with at least 50 words"
  - Recovery: Prompt for more content or offer generic analysis

### Analysis Layer Errors

**Analysis Errors:**
- **InvalidModeError:** Thrown when unsupported analysis mode is specified
  - User message: "Please select a valid analysis mode: Job Application, Hackathon, or Startup/Internship"
  - Recovery: Display mode selection UI
- **InsufficientDataError:** Thrown when resume lacks minimum required sections
  - User message: "Your resume needs at least contact information and one of: education, experience, or projects"
  - Recovery: Suggest minimum content requirements

**Scoring Errors:**
- All scoring functions are designed to never throw errors
- Missing data results in lower scores with explanatory feedback
- Invalid inputs are sanitized before scoring

### Integration Errors

**Claude API Errors:**
- **RateLimitError:** API rate limit exceeded
  - User message: "We're experiencing high demand. Please try again in a few minutes"
  - Recovery: Implement exponential backoff, queue request
- **APIError:** General API failure
  - User message: "We're having trouble processing your request. Please try again"
  - Recovery: Retry with exponential backoff (max 3 attempts)
- **TimeoutError:** API request timeout
  - User message: "Analysis is taking longer than expected. Please try again"
  - Recovery: Retry with longer timeout

### Data Layer Errors

**Storage Errors:**
- **StorageError:** Database write failure
  - User message: "We couldn't save your analysis. Your results are still available in this session"
  - Recovery: Retry save, offer export option
- **RetrievalError:** Database read failure
  - User message: "We couldn't load your history. Please try again"
  - Recovery: Retry with exponential backoff

**Access Control Errors:**
- **UnauthorizedError:** User attempting to access another user's data
  - User message: "You don't have permission to access this resource"
  - Recovery: Redirect to user's own dashboard
  - Security: Log potential security violation

### Error Logging

All errors are logged with:
- Timestamp
- User ID (if authenticated)
- Error type and message
- Stack trace (for debugging)
- Request context (resume ID, job ID, mode)
- Recovery action taken

Logs are structured for easy querying and monitoring:
```
{
  timestamp: "2024-01-15T10:30:00Z",
  level: "ERROR",
  error_type: "ParsingError",
  user_id: "user_123",
  resume_id: "resume_456",
  message: "Failed to extract text from PDF",
  stack_trace: "...",
  recovery: "Prompted user for new upload"
}
```

## Testing Strategy

The Smart Resume Analyzer requires comprehensive testing across multiple dimensions: parsing accuracy, analysis correctness, scoring validity, and user experience. We employ a dual testing approach combining unit tests for specific scenarios and property-based tests for universal correctness guarantees.

### Testing Approach

**Unit Tests:**
- Specific examples demonstrating correct behavior
- Edge cases (empty resumes, missing sections, unusual formatting)
- Error conditions (corrupted files, API failures, invalid inputs)
- Integration points between components
- UI rendering and user interactions

**Property-Based Tests:**
- Universal properties that hold for all inputs
- Comprehensive input coverage through randomization
- Minimum 100 iterations per property test
- Each test references its design document property

### Property-Based Testing Configuration

We will use **Hypothesis** (for Python) or **fast-check** (for TypeScript/JavaScript) as the property-based testing library. Each property test will:
- Run minimum 100 iterations with randomly generated inputs
- Be tagged with a comment referencing the design property
- Tag format: `# Feature: smart-resume-analyzer, Property {number}: {property_text}`

### Test Coverage by Component

**Resume Parser Tests:**
- Unit tests:
  - Parse sample PDF resume with all sections
  - Parse sample DOCX resume with all sections
  - Handle resume with missing contact information
  - Handle resume with non-standard formatting
  - Reject corrupted PDF file
  - Reject unsupported file format (e.g., .txt, .rtf)
- Property tests:
  - Property 1: Resume Parsing Completeness
  - Property 2: Resume Parsing Error Handling

**Job Description Parser Tests:**
- Unit tests:
  - Parse job description with all requirement types
  - Parse job description with minimal information
  - Handle job description with unusual formatting
  - Extract experience requirements in various formats ("2-5 years", "minimum 3 years")
- Property tests:
  - Property 3: Job Description Parsing Completeness

**Analysis Engine Tests:**
- Unit tests:
  - Analyze resume in Job Application mode
  - Analyze resume in Hackathon mode
  - Analyze resume in Startup/Internship mode
  - Switch modes and verify different results
  - Handle resume with no matching skills
- Property tests:
  - Property 4: Analysis Mode Consistency
  - Property 5: Mode Switching Idempotence
  - Property 15: Hackathon Mode Evaluation Criteria

**Score Calculator Tests:**
- Unit tests:
  - Calculate scores for perfect resume match
  - Calculate scores for zero-match resume
  - Calculate scores for resume with India tech stack
  - Verify composite score formula with known inputs
  - Flag sub-score below 60
- Property tests:
  - Property 6: Score Range Validity
  - Property 7: Composite Score Calculation
  - Property 8: Score Display Completeness
  - Property 9: Low Score Flagging

**Skill Gap Analyzer Tests:**
- Unit tests:
  - Identify existing skills in resume
  - Identify missing skills from job description
  - Detect India tech stack (UPI, ONDC, DigiLocker)
  - Handle resume with no skills section
  - Handle job description with no technical requirements
- Property tests:
  - Property 10: Skill Gap Partitioning
  - Property 11: India Tech Stack Detection
  - Property 12: Skill Gap Display Completeness

**Feedback Generator Tests:**
- Unit tests:
  - Generate feedback for strong resume
  - Generate feedback for weak resume
  - Generate feedback for resume with hackathon projects
  - Verify feedback includes all required sections
- Property tests:
  - Property 13: Feedback Completeness
  - Property 14: Hackathon Project Feedback

**Hackathon Intelligence Tests:**
- Unit tests:
  - Detect Smart India Hackathon project
  - Detect ImpactNexus project
  - Detect Hack2Skill project
  - Provide platform-specific advice
  - Suggest quantification metrics
- Property tests:
  - Property 16: Platform-Specific Hackathon Advice
  - Property 17: Hackathon Achievement Quantification

**Roadmap Generator Tests:**
- Unit tests:
  - Generate roadmap for low-scoring resume
  - Generate roadmap for high-scoring resume
  - Verify roadmap has all three time categories
  - Verify action items have time estimates
  - Verify India tech stack learning paths included when needed
- Property tests:
  - Property 18: Roadmap Generation Completeness
  - Property 19: Roadmap Prioritization
  - Property 20: Roadmap Specificity
  - Property 21: India Tech Stack Roadmap Integration

**Resource Recommender Tests:**
- Unit tests:
  - Recommend resources for Python skill gap
  - Recommend resources for React skill gap
  - Recommend resources for UPI integration skill gap
  - Verify all resources have valid URLs
  - Verify resources are free or low-cost
- Property tests:
  - Property 22: Resource Recommendation Completeness
  - Property 23: Resource Accessibility
  - Property 24: India-Specific Resource Recommendations

**Data Storage Tests:**
- Unit tests:
  - Store and retrieve resume data
  - Store and retrieve job description
  - Store and retrieve analysis result
  - Retrieve analysis history for user
  - Compare scores across multiple analyses
  - Verify user cannot access another user's data
- Property tests:
  - Property 25: Score Persistence Round Trip
  - Property 26: Shareable Report Generation
  - Property 27: Data Persistence Round Trip
  - Property 28: Re-Analysis Consistency
  - Property 29: Score Comparison Correctness
  - Property 30: Data Access Control

**Error Handling Tests:**
- Unit tests:
  - Handle corrupted PDF file
  - Handle unsupported file format
  - Handle empty job description
  - Handle short resume (< 200 words)
  - Handle Claude API rate limit error
  - Handle Claude API timeout
  - Handle database write failure
  - Handle unauthorized access attempt
- Property tests:
  - Property 31: Upload Error Messaging
  - Property 32: Short Resume Warning
  - Property 33: Low Confidence Notification
  - Property 34: Error Logging and User Messaging

**Integration Tests:**
- End-to-end analysis workflow (upload → parse → analyze → display)
- Mode switching workflow
- Score tracking workflow (multiple analyses over time)
- Shareable report generation workflow
- Error recovery workflows

### Test Data Strategy

**Resume Test Data:**
- Sample resumes for various profiles:
  - Fresh graduate with no experience
  - Student with internship experience
  - Student with hackathon projects
  - Student with India tech stack experience
  - Student with international experience
- Generated resumes with random but valid data
- Edge case resumes (minimal content, unusual formatting)

**Job Description Test Data:**
- Sample job descriptions for various roles:
  - MAANG software engineer
  - Startup full-stack developer
  - Service company Java developer
  - Internship position
- Generated job descriptions with random requirements
- Edge case job descriptions (minimal requirements, unusual formatting)

**Property Test Generators:**
- Resume generator: Creates valid ResumeData with random but realistic content
- Job description generator: Creates valid JobRequirements with random skills
- Skill generator: Creates random skill names from predefined categories
- Score generator: Creates random but valid score values (0-100)
- User ID generator: Creates random user identifiers

### Continuous Testing

- All tests run on every commit (CI/CD pipeline)
- Property tests run with 100 iterations in CI, 1000 iterations nightly
- Integration tests run on staging environment before production deployment
- Performance tests monitor analysis latency and throughput
- Security tests verify access control and data isolation

### Success Criteria

- Unit test coverage: > 80% of code
- Property test coverage: All 34 properties implemented and passing
- Integration test coverage: All critical user workflows
- Zero high-severity bugs in production
- Analysis latency: < 10 seconds for 95th percentile
- Error rate: < 1% of all analyses
