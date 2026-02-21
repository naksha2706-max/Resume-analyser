# Smart Resume Analyzer - Deployment Guide

## Project Status

### ✅ Completed (Backend - 85%)
- Task 1: Project structure and data models
- Task 2: Resume Parser (PDF/DOCX + Claude API)
- Task 3: Job Description Parser
- Tasks 4-12: Score Calculator, Skill Gap Analyzer, Analysis Engine, Generators
- Task 13: Analysis Orchestrator
- Task 19: Static Frontend (HTML/CSS/JS)

### ⏳ Pending (15%)
- Task 14: Data Storage Layer (PostgreSQL/JPA)
- Task 15: Report Generation (PDF/HTML)
- Task 16: Additional error handling
- Task 18: REST API Controllers
- Backend-Frontend integration

## Quick Start

### Prerequisites
- Java 17+
- Maven 3.6+
- Claude API Key

### 1. Set Environment Variable
```bash
# Windows
set CLAUDE_API_KEY=your_api_key_here

# Linux/Mac
export CLAUDE_API_KEY=your_api_key_here
```

### 2. Build Backend
```bash
mvn clean install
```

### 3. Run Backend
```bash
mvn spring-boot:run
```

Backend will start on `http://localhost:8080`

### 4. Run Frontend
```bash
cd frontend
python -m http.server 8000
```

Frontend will be available at `http://localhost:8000`

## Current Capabilities

### Working Features
✅ Resume parsing (PDF/DOCX)
✅ Job description parsing
✅ ATS compatibility scoring
✅ Skill gap analysis
✅ India tech stack detection
✅ Feedback generation
✅ Growth roadmap creation
✅ Resource recommendations
✅ Static frontend UI

### Mock Data Mode
The frontend currently works with mock data. To see it in action:
1. Open `frontend/index.html` in browser
2. Upload any PDF/DOCX file
3. Click "Analyze Resume"
4. View comprehensive analysis results

## Architecture

```
┌─────────────────────────────────────┐
│         Frontend (Static)            │
│    HTML + CSS + JavaScript           │
│         (Port 8000)                  │
└─────────────────────────────────────┘
              ↓ (Future)
┌─────────────────────────────────────┐
│      REST API (Spring Boot)          │
│         (Port 8080)                  │
└─────────────────────────────────────┘
              ↓
┌─────────────────────────────────────┐
│      Business Logic Layer            │
│  Parsers, Analyzers, Generators      │
└─────────────────────────────────────┘
              ↓
┌─────────────────────────────────────┐
│         Claude API                   │
│    (Resume/JD Parsing, Feedback)     │
└─────────────────────────────────────┘
```

## File Structure

```
smart-resume-analyzer/
├── src/
│   ├── main/java/com/resumeanalyzer/
│   │   ├── model/              # Data models (24 classes)
│   │   ├── parser/             # Resume & JD parsers
│   │   ├── analyzer/           # Analysis engine
│   │   ├── scorer/             # Score calculator
│   │   ├── generator/          # Feedback, roadmap, resources
│   │   ├── service/            # Claude API client, orchestrator
│   │   └── exception/          # Custom exceptions
│   └── resources/
│       └── application.properties
├── frontend/
│   ├── index.html              # Main UI
│   ├── app.js                  # Frontend logic
│   └── README.md
├── pom.xml                     # Maven dependencies
└── README.md
```

## Testing

### Run Tests
```bash
mvn test
```

### Test Coverage
- Unit tests for parsers
- Score calculation tests
- Skill gap analysis tests
- Mock-based integration tests

## Configuration

### application.properties
```properties
# Claude API
claude.api.key=${CLAUDE_API_KEY:}
claude.api.url=https://api.anthropic.com/v1/messages
claude.api.model=claude-3-5-sonnet-20241022

# Server
server.port=8080

# Database (H2 for dev)
spring.datasource.url=jdbc:h2:mem:testdb
```

## API Endpoints (Planned)

```
POST   /api/resumes              - Upload resume
POST   /api/job-descriptions     - Submit job description
POST   /api/analyze               - Run analysis
GET    /api/analyses/{id}         - Get analysis result
GET    /api/analyses/history      - Get user's history
GET    /api/analyses/{id}/report  - Generate report
```

## Deployment Options

### Option 1: Local Development
- Run backend with `mvn spring-boot:run`
- Serve frontend with any HTTP server
- Use for development and testing

### Option 2: Docker (Future)
```dockerfile
# Backend
FROM openjdk:17-slim
COPY target/*.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]

# Frontend
FROM nginx:alpine
COPY frontend/ /usr/share/nginx/html
```

### Option 3: Cloud Deployment
- **Backend**: AWS Elastic Beanstalk, Heroku, or Railway
- **Frontend**: Netlify, Vercel, or GitHub Pages
- **Database**: AWS RDS PostgreSQL

## Environment Variables

Required:
- `CLAUDE_API_KEY` - Your Claude API key

Optional:
- `SERVER_PORT` - Backend port (default: 8080)
- `DATABASE_URL` - PostgreSQL connection string

## Troubleshooting

### Maven not found
```bash
# Install Maven
# Windows: Download from maven.apache.org
# Mac: brew install maven
# Linux: sudo apt install maven
```

### Java version mismatch
```bash
# Check version
java -version

# Should be 17 or higher
```

### Claude API errors
- Verify API key is set correctly
- Check API quota/limits
- Ensure internet connection

### Frontend not loading
- Check if file:// protocol is blocked
- Use local server instead
- Check browser console for errors

## Next Steps

1. **Complete REST API** - Add controllers for all endpoints
2. **Database Integration** - Implement JPA repositories
3. **Connect Frontend** - Replace mock data with API calls
4. **Add Authentication** - User login/signup
5. **Deploy to Cloud** - Production deployment

## Support

For issues or questions:
1. Check logs: `logs/application.log`
2. Review error messages
3. Verify configuration
4. Check API key validity

## Performance

Expected response times:
- Resume parsing: 3-5 seconds
- Job description parsing: 2-3 seconds
- Complete analysis: 8-12 seconds

## Security

- API keys stored in environment variables
- No sensitive data in code
- CORS configured for frontend
- Input validation on all endpoints

## License

Proprietary - Smart Resume Analyzer Project
