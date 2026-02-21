# Smart Resume Analyzer

AI-powered resume intelligence system designed specifically for Indian engineering students from Tier-2 and Tier-3 colleges.

## Overview

The Smart Resume Analyzer addresses the critical problem of high resume rejection rates (75% before human review) by providing India-specific resume analysis, ATS compatibility scoring, and actionable feedback calibrated to Indian hiring patterns and technical ecosystems.

## Features

- **Three Analysis Modes**: Job Application, Hackathon, and Startup/Internship
- **ATS Compatibility Scoring**: Four sub-scores (keyword match, formatting, impact metrics, India-market relevance)
- **Skill Gap Analysis**: Identifies existing skills, missing skills, and India-specific advantages (UPI, ONDC, DigiLocker)
- **Simulated Recruiter Feedback**: Verbatim feedback from Indian tech recruiter perspective
- **Personalized Growth Roadmap**: Time-boxed action plan with specific steps
- **Curated Learning Resources**: YouTube channels, certifications, project ideas

## Tech Stack

- **Backend**: Java 17, Spring Boot 3.2
- **Document Processing**: Apache PDFBox, Apache POI
- **Database**: PostgreSQL (production), H2 (development)
- **Testing**: JUnit 5, jqwik (property-based testing)
- **Build Tool**: Maven

## Project Structure

```
smart-resume-analyzer/
├── src/
│   ├── main/
│   │   ├── java/com/resumeanalyzer/
│   │   │   ├── model/              # Data models
│   │   │   ├── parser/             # Resume and job description parsers
│   │   │   ├── analyzer/           # Analysis engine
│   │   │   ├── scorer/             # Score calculator
│   │   │   ├── generator/          # Feedback and roadmap generators
│   │   │   └── controller/         # REST API controllers
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       ├── java/com/resumeanalyzer/
│       └── resources/
├── pom.xml
└── README.md
```

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+

### Build

```bash
mvn clean install
```

### Run Tests

```bash
mvn test
```

### Run Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## Development

This project follows spec-driven development methodology with:
- Comprehensive requirements document
- Detailed design with 34 correctness properties
- Property-based testing for universal correctness guarantees
- Unit testing for specific scenarios

See `.kiro/specs/smart-resume-analyzer/` for complete specification.

## License

Proprietary
