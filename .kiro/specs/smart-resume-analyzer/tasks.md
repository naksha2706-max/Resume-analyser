# Implementation Plan: Smart Resume Analyzer

## Overview

This implementation plan breaks down the Smart Resume Analyzer into discrete coding tasks. The system will be built in Java with a layered architecture: data models, parsing layer, analysis layer, application layer, and presentation layer. Each task builds incrementally, with testing integrated throughout to validate correctness early.

## Tasks

- [x] 1. Set up project structure and core data models
  - Create Maven/Gradle project with dependencies (Apache PDFBox, Apache POI, Jackson, Spring Boot)
  - Define core data model classes: ResumeData, JobRequirements, AnalysisResult, ScoreBreakdown, SkillGapReport, FeedbackReport, GrowthRoadmap, ResourceList
  - Implement data model validation and serialization
  - Set up testing framework (JUnit 5, Hypothesis-like library for property testing)
  - _Requirements: 1.1-1.8, 2.1-2.5, 10.1-10.6, 11.1-11.6_

- [ ]* 1.1 Write property test for data model serialization
  - **Property 27: Data Persistence Round Trip**
  - **Validates: Requirements 11.1, 11.2**

- [x] 2. Implement Resume Parser component
  - [x] 2.1 Create ResumeParser interface and implementation class
    - Implement PDF text extraction using Apache PDFBox
    - Implement DOCX text extraction using Apache POI
    - Create methods for extracting contact information, education, experience, skills, and projects
    - _Requirements: 1.1, 1.2_

  - [x] 2.2 Integrate Claude API for structured data extraction
    - Set up Claude API client with authentication
    - Create prompts for extracting resume sections
    - Parse Claude responses into ResumeData objects
    - _Requirements: 1.3, 1.4, 1.5, 1.6, 1.7_

  - [x] 2.3 Implement error handling for parsing failures
    - Handle UnsupportedFormatError for non-PDF/DOCX files
    - Handle CorruptedFileError for unreadable files
    - Handle ParsingError for extraction failures
    - Return descriptive error messages
    - _Requirements: 1.8, 12.1_

  - [ ]* 2.4 Write property test for resume parsing completeness
    - **Property 1: Resume Parsing Completeness**
    - **Validates: Requirements 1.1, 1.2, 1.3, 1.4, 1.5, 1.6, 1.7**

  - [ ]* 2.5 Write property test for resume parsing error handling
    - **Property 2: Resume Parsing Error Handling**
    - **Validates: Requirements 1.8**

  - [x]* 2.6 Write unit tests for resume parser
    - Test parsing sample PDF resume with all sections
    - Test parsing sample DOCX resume with all sections
    - Test handling corrupted file
    - Test handling unsupported format
    - _Requirements: 1.1-1.8_

- [x] 3. Implement Job Description Parser component
  - [x] 3.1 Create JobDescriptionParser interface and implementation
    - Implement text preprocessing and cleaning
    - Integrate Claude API for requirement extraction
    - Parse skills, experience, education, and domain requirements
    - Categorize requirements as required vs. preferred
    - _Requirements: 2.1, 2.2, 2.3, 2.4, 2.5_

  - [ ]* 3.2 Write property test for job description parsing completeness
    - **Property 3: Job Description Parsing Completeness**
    - **Validates: Requirements 2.1, 2.2, 2.3, 2.4, 2.5**

  - [ ]* 3.3 Write unit tests for job description parser
    - Test parsing job description with all requirement types
    - Test parsing minimal job description
    - Test extracting experience requirements in various formats
    - _Requirements: 2.1-2.5_

- [x] 4. Checkpoint - Ensure parsing layer tests pass
  - Ensure all tests pass, ask the user if questions arise.

- [x] 5. Implement Score Calculator component
  - [x] 5.1 Create ScoreCalculator class with scoring algorithms
    - Implement keyword match scoring (0-100)
    - Implement formatting scoring (0-100)
    - Implement impact metrics scoring (0-100)
    - Implement India-market relevance scoring (0-100)
    - Implement composite score calculation with weights
    - _Requirements: 4.1, 4.2, 4.3, 4.4, 10.1, 10.2_

  - [x] 5.2 Implement score flagging and interpretation
    - Flag sub-scores below 60 as requiring attention
    - Generate score interpretation (Needs Improvement, Good, Excellent)
    - Create recommendations for improving each sub-score
    - _Requirements: 4.6, 4.7, 10.4_

  - [ ]* 5.3 Write property test for score range validity
    - **Property 6: Score Range Validity**
    - **Validates: Requirements 4.1, 4.2, 4.3, 4.4, 10.1**

  - [ ]* 5.4 Write property test for composite score calculation
    - **Property 7: Composite Score Calculation**
    - **Validates: Requirements 10.2**

  - [ ]* 5.5 Write property test for low score flagging
    - **Property 9: Low Score Flagging**
    - **Validates: Requirements 4.7**

  - [ ]* 5.6 Write unit tests for score calculator
    - Test scoring perfect resume match
    - Test scoring zero-match resume
    - Test scoring resume with India tech stack
    - Test composite score formula with known inputs
    - _Requirements: 4.1-4.7, 10.1-10.4_

- [x] 6. Implement Skill Gap Analyzer component
  - [x] 6.1 Create SkillGapAnalyzer class
    - Implement skill matching algorithm (existing skills)
    - Implement missing skill identification
    - Implement India tech stack detection (UPI, ONDC, DigiLocker, Aadhaar, DPI)
    - Categorize skills into three tiers
    - _Requirements: 5.1, 5.2, 5.3, 5.4_

  - [ ]* 6.2 Write property test for skill gap partitioning
    - **Property 10: Skill Gap Partitioning**
    - **Validates: Requirements 5.1, 5.2, 5.4**

  - [ ]* 6.3 Write property test for India tech stack detection
    - **Property 11: India Tech Stack Detection**
    - **Validates: Requirements 5.3, 5.6**

  - [ ]* 6.4 Write unit tests for skill gap analyzer
    - Test identifying existing skills
    - Test identifying missing skills
    - Test detecting India tech stack
    - Test handling resume with no skills section
    - _Requirements: 5.1-5.6_

- [x] 7. Implement Analysis Engine component
  - [x] 7.1 Create AnalysisEngine interface and mode-specific implementations
    - Create AnalysisMode enum (JOB_APPLICATION, HACKATHON, STARTUP_INTERNSHIP)
    - Implement JobApplicationAnalyzer (MAANG, startups, service companies criteria)
    - Implement HackathonAnalyzer (innovation, social impact, technical execution)
    - Implement StartupInternshipAnalyzer (learning potential, adaptability)
    - _Requirements: 3.1, 3.2, 3.3_

  - [x] 7.2 Implement mode selection and switching
    - Create mode selector with UI integration
    - Implement re-analysis with different modes
    - Display mode-specific evaluation criteria
    - _Requirements: 3.4, 3.5_

  - [ ]* 7.3 Write property test for analysis mode consistency
    - **Property 4: Analysis Mode Consistency**
    - **Validates: Requirements 3.1, 3.2, 3.3, 3.4**

  - [ ]* 7.4 Write property test for mode switching idempotence
    - **Property 5: Mode Switching Idempotence**
    - **Validates: Requirements 3.5**

  - [ ]* 7.5 Write property test for hackathon mode evaluation
    - **Property 15: Hackathon Mode Evaluation Criteria**
    - **Validates: Requirements 7.1, 7.2, 7.3**

  - [ ]* 7.6 Write unit tests for analysis engine
    - Test analysis in Job Application mode
    - Test analysis in Hackathon mode
    - Test analysis in Startup/Internship mode
    - Test mode switching
    - _Requirements: 3.1-3.5, 7.1-7.3_

- [x] 8. Checkpoint - Ensure analysis layer tests pass
  - Ensure all tests pass, ask the user if questions arise.

- [x] 9. Implement Feedback Generator component
  - [x] 9.1 Create FeedbackGenerator class with Claude integration
    - Implement prompt engineering for Indian tech recruiter perspective
    - Generate overall impression, strengths, weaknesses, recommendations
    - Include India-market specific observations
    - Use conversational, constructive tone
    - _Requirements: 6.1, 6.2, 6.3, 6.4, 6.6_

  - [x] 9.2 Implement hackathon-specific feedback
    - Detect hackathon projects in resume
    - Evaluate project presentation and impact articulation
    - Provide platform-specific advice (Smart India Hackathon, ImpactNexus, Hack2Skill)
    - Suggest quantification metrics and framing strategies
    - _Requirements: 6.5, 7.4, 7.5, 7.6_

  - [ ]* 9.3 Write property test for feedback completeness
    - **Property 13: Feedback Completeness**
    - **Validates: Requirements 6.1, 6.2, 6.3**

  - [ ]* 9.4 Write property test for hackathon project feedback
    - **Property 14: Hackathon Project Feedback**
    - **Validates: Requirements 6.5**

  - [ ]* 9.5 Write property test for platform-specific hackathon advice
    - **Property 16: Platform-Specific Hackathon Advice**
    - **Validates: Requirements 7.4**

  - [ ]* 9.6 Write property test for hackathon achievement quantification
    - **Property 17: Hackathon Achievement Quantification**
    - **Validates: Requirements 7.5, 7.6**

  - [ ]* 9.7 Write unit tests for feedback generator
    - Test generating feedback for strong resume
    - Test generating feedback for weak resume
    - Test generating feedback with hackathon projects
    - _Requirements: 6.1-6.6, 7.4-7.6_

- [x] 10. Implement Roadmap Generator component
  - [x] 10.1 Create RoadmapGenerator class
    - Implement action item generation based on analysis results
    - Organize items into short-term (1-2 weeks), medium-term (3-4 weeks), long-term (5-6 weeks)
    - Assign time estimates and impact descriptions
    - Prioritize by expected impact on ATS scores
    - Generate specific, actionable steps
    - _Requirements: 8.1, 8.2, 8.3, 8.4, 8.5_

  - [x] 10.2 Implement India tech stack learning path integration
    - Detect missing India tech stack skills
    - Generate specific projects or learning paths for UPI, ONDC, DigiLocker, etc.
    - _Requirements: 8.6_

  - [ ]* 10.3 Write property test for roadmap generation completeness
    - **Property 18: Roadmap Generation Completeness**
    - **Validates: Requirements 8.1, 8.2, 8.4**

  - [ ]* 10.4 Write property test for roadmap prioritization
    - **Property 19: Roadmap Prioritization**
    - **Validates: Requirements 8.3**

  - [ ]* 10.5 Write property test for roadmap specificity
    - **Property 20: Roadmap Specificity**
    - **Validates: Requirements 8.5**

  - [ ]* 10.6 Write property test for India tech stack roadmap integration
    - **Property 21: India Tech Stack Roadmap Integration**
    - **Validates: Requirements 8.6**

  - [ ]* 10.7 Write unit tests for roadmap generator
    - Test generating roadmap for low-scoring resume
    - Test generating roadmap for high-scoring resume
    - Test India tech stack learning paths
    - _Requirements: 8.1-8.6_

- [x] 11. Implement Resource Recommender component
  - [x] 11.1 Create ResourceRecommender class with curated resource database
    - Build resource database (YouTube channels, certifications, project ideas, documentation)
    - Implement resource matching algorithm for skill gaps
    - Filter for free/low-cost resources (< ₹5000 or $50)
    - Prioritize India-specific resources (NPTEL, government API docs)
    - Ensure all resources have valid URLs
    - _Requirements: 9.1, 9.2, 9.3, 9.4, 9.5_

  - [x] 11.2 Implement India-specific resource recommendations
    - Create India tech stack resource mappings
    - Include official documentation for UPI, ONDC, DigiLocker, Aadhaar APIs
    - _Requirements: 9.6_

  - [ ]* 11.3 Write property test for resource recommendation completeness
    - **Property 22: Resource Recommendation Completeness**
    - **Validates: Requirements 9.1, 9.2, 9.3**

  - [ ]* 11.4 Write property test for resource accessibility
    - **Property 23: Resource Accessibility**
    - **Validates: Requirements 9.4, 9.5**

  - [ ]* 11.5 Write property test for India-specific resource recommendations
    - **Property 24: India-Specific Resource Recommendations**
    - **Validates: Requirements 9.6**

  - [ ]* 11.6 Write unit tests for resource recommender
    - Test recommending resources for Python skill gap
    - Test recommending resources for React skill gap
    - Test recommending resources for UPI integration
    - _Requirements: 9.1-9.6_

- [x] 12. Checkpoint - Ensure generation components tests pass
  - Ensure all tests pass, ask the user if questions arise.

- [x] 13. Implement Analysis Orchestrator
  - [x] 13.1 Create AnalysisOrchestrator class to coordinate workflow
    - Implement run_analysis method coordinating all components
    - Parse resume → Parse job description → Run analysis → Calculate scores
    - Analyze skill gaps → Generate feedback → Generate roadmap → Recommend resources
    - Assemble complete AnalysisResult
    - Handle workflow errors with proper error wrapping
    - _Requirements: 1.1-12.6_

  - [ ]* 13.2 Write unit tests for analysis orchestrator
    - Test end-to-end analysis workflow
    - Test error handling at each stage
    - _Requirements: 1.1-12.6_

- [ ] 14. Implement Data Storage Layer
  - [ ] 14.1 Create repository interfaces and implementations
    - Create ResumeRepository for storing/retrieving resumes
    - Create JobDescriptionRepository for storing/retrieving job descriptions
    - Create AnalysisRepository for storing/retrieving analysis results
    - Create UserRepository for user profiles and authentication
    - Implement using JPA/Hibernate with appropriate database (PostgreSQL recommended)
    - _Requirements: 11.1, 11.2, 11.3_

  - [ ] 14.2 Implement analysis history and score tracking
    - Create methods for retrieving user's analysis history
    - Implement score comparison across multiple analyses
    - Track improvement over time
    - _Requirements: 11.4, 11.5_

  - [ ] 14.3 Implement access control and security
    - Implement user authentication and authorization
    - Ensure users can only access their own data
    - Log unauthorized access attempts
    - _Requirements: 11.6_

  - [ ]* 14.4 Write property test for score persistence round trip
    - **Property 25: Score Persistence Round Trip**
    - **Validates: Requirements 10.5, 11.1, 11.3**

  - [ ]* 14.5 Write property test for re-analysis consistency
    - **Property 28: Re-Analysis Consistency**
    - **Validates: Requirements 11.4**

  - [ ]* 14.6 Write property test for score comparison correctness
    - **Property 29: Score Comparison Correctness**
    - **Validates: Requirements 11.5**

  - [ ]* 14.7 Write property test for data access control
    - **Property 30: Data Access Control**
    - **Validates: Requirements 11.6**

  - [ ]* 14.8 Write unit tests for data storage layer
    - Test storing and retrieving resume
    - Test storing and retrieving job description
    - Test retrieving analysis history
    - Test unauthorized access prevention
    - _Requirements: 11.1-11.6_

- [ ] 15. Implement shareable report generation
  - [ ] 15.1 Create ReportGenerator class
    - Generate shareable report with composite score, highlights, recommendations
    - Support multiple formats (PDF, HTML, JSON)
    - Include visual score indicators
    - _Requirements: 10.6_

  - [ ]* 15.2 Write property test for shareable report generation
    - **Property 26: Shareable Report Generation**
    - **Validates: Requirements 10.6**

  - [ ]* 15.3 Write unit tests for report generator
    - Test generating PDF report
    - Test generating HTML report
    - _Requirements: 10.6_

- [ ] 16. Implement comprehensive error handling
  - [ ] 16.1 Create custom exception classes
    - UnsupportedFormatError, CorruptedFileError, ParsingError
    - EmptyDescriptionError, InvalidModeError, InsufficientDataError
    - RateLimitError, APIError, TimeoutError
    - StorageError, RetrievalError, UnauthorizedError
    - _Requirements: 12.1-12.6_

  - [ ] 16.2 Implement error logging infrastructure
    - Set up structured logging with timestamps, user IDs, error types
    - Log all errors with context and recovery actions
    - _Requirements: 12.5_

  - [ ] 16.3 Implement user-friendly error messaging
    - Map technical errors to user-friendly messages
    - Provide recovery suggestions for each error type
    - _Requirements: 12.1, 12.2, 12.4, 12.5_

  - [ ]* 16.4 Write property test for upload error messaging
    - **Property 31: Upload Error Messaging**
    - **Validates: Requirements 12.1**

  - [ ]* 16.5 Write property test for short resume warning
    - **Property 32: Short Resume Warning**
    - **Validates: Requirements 12.2**

  - [ ]* 16.6 Write property test for low confidence notification
    - **Property 33: Low Confidence Notification**
    - **Validates: Requirements 12.4**

  - [ ]* 16.7 Write property test for error logging and user messaging
    - **Property 34: Error Logging and User Messaging**
    - **Validates: Requirements 12.5**

  - [ ]* 16.8 Write unit tests for error handling
    - Test handling corrupted file
    - Test handling unsupported format
    - Test handling short resume
    - Test handling API errors
    - Test handling database errors
    - _Requirements: 12.1-12.6_

- [x] 17. Checkpoint - Ensure all backend tests pass
  - Ensure all tests pass, ask the user if questions arise.

- [ ] 18. Implement REST API layer with Spring Boot
  - [ ] 18.1 Create REST controllers
    - POST /api/resumes - Upload resume
    - POST /api/job-descriptions - Submit job description
    - POST /api/analyze - Run analysis
    - GET /api/analyses/{id} - Get analysis result
    - GET /api/analyses/history - Get user's analysis history
    - GET /api/analyses/{id}/report - Generate shareable report
    - POST /api/analyses/{id}/compare - Compare with previous analysis
    - _Requirements: 1.1-12.6_

  - [ ] 18.2 Implement request/response DTOs
    - Create DTOs for all API endpoints
    - Implement validation annotations
    - _Requirements: 1.1-12.6_

  - [ ] 18.3 Implement API error handling
    - Create global exception handler
    - Map exceptions to appropriate HTTP status codes
    - Return structured error responses
    - _Requirements: 12.1-12.6_

  - [ ]* 18.4 Write integration tests for REST API
    - Test complete analysis workflow via API
    - Test error responses
    - Test authentication and authorization
    - _Requirements: 1.1-12.6_

- [-] 19. Implement web UI with React/Vue/Angular
  - [ ] 19.1 Create resume upload interface
    - File upload component with drag-and-drop
    - File format validation
    - Upload progress indicator
    - _Requirements: 1.1, 1.2, 1.8, 12.1_

  - [ ] 19.2 Create job description input interface
    - Text area for job description
    - Character count and validation
    - _Requirements: 2.1-2.5_

  - [ ] 19.3 Create analysis mode selector
    - Radio buttons or dropdown for mode selection
    - Display mode-specific criteria
    - _Requirements: 3.1-3.5_

  - [ ] 19.4 Create score display components
    - Visual ring indicator for composite score
    - Progress bars for four sub-scores
    - Score interpretation text
    - Flags for low scores
    - _Requirements: 4.1-4.7, 10.1-10.4_

  - [ ] 19.5 Create skill gap visualization
    - Three-tier skill categorization display
    - Visual highlighting for India tech stack
    - _Requirements: 5.1-5.6_

  - [ ] 19.6 Create feedback display component
    - Conversational feedback presentation
    - Sections for strengths, weaknesses, recommendations
    - _Requirements: 6.1-6.6_

  - [ ] 19.7 Create roadmap display component
    - Timeline visualization for short/medium/long-term items
    - Action item cards with time estimates and impact
    - _Requirements: 8.1-8.6_

  - [ ] 19.8 Create resource recommendations display
    - Categorized resource lists (YouTube, certifications, projects)
    - Clickable links to resources
    - _Requirements: 9.1-9.6_

  - [ ] 19.9 Create analysis history and comparison interface
    - List of previous analyses
    - Score tracking over time (line chart)
    - Comparison view for two analyses
    - _Requirements: 11.3, 11.4, 11.5_

  - [ ] 19.10 Create shareable report interface
    - Generate and download report button
    - Preview of shareable report
    - _Requirements: 10.6_

  - [ ] 19.11 Implement error handling and user guidance
    - Error message displays
    - Help documentation and tooltips
    - First-time user onboarding
    - _Requirements: 12.1-12.6_

- [ ]* 19.12 Write property test for score display completeness
  - **Property 8: Score Display Completeness**
  - **Validates: Requirements 4.5, 4.6, 10.3, 10.4**

- [ ]* 19.13 Write property test for skill gap display completeness
  - **Property 12: Skill Gap Display Completeness**
  - **Validates: Requirements 5.5**

- [ ]* 19.14 Write UI integration tests
  - Test complete user workflow from upload to report
  - Test mode switching
  - Test error scenarios
  - _Requirements: 1.1-12.6_

- [x] 20. Final checkpoint - End-to-end testing
  - Run all unit tests, property tests, integration tests
  - Test complete user workflows
  - Verify all 34 correctness properties pass
  - Ensure all tests pass, ask the user if questions arise.

## Notes

- Tasks marked with `*` are optional and can be skipped for faster MVP
- Each task references specific requirements for traceability
- Property tests validate universal correctness properties with minimum 100 iterations
- Unit tests validate specific examples and edge cases
- Checkpoints ensure incremental validation throughout development
- The implementation uses Java with Spring Boot for backend, React/Vue/Angular for frontend
- Claude API is used for natural language understanding and generation
- Database: PostgreSQL recommended for production, H2 for development/testing
