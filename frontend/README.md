# Smart Resume Analyzer - Static Frontend

## Overview

This is a fully functional static HTML/CSS/JavaScript frontend for the Smart Resume Analyzer. It works standalone with mock data and can be easily connected to the backend API later.

## Features

✅ **Resume Upload** - Drag & drop or click to upload PDF/DOCX files
✅ **Three Analysis Modes** - Job Application, Hackathon, Startup/Internship
✅ **Job Description Input** - Optional job description for better analysis
✅ **Comprehensive Results Display**:
- Composite score with visual ring indicator
- Four sub-scores with progress bars
- Skill gap analysis (existing, missing, India-specific)
- Recruiter-style feedback
- Personalized growth roadmap
- Curated learning resources

## How to Run

### Option 1: Direct File Open
1. Simply open `index.html` in your web browser
2. That's it! No server needed for the static version

### Option 2: Local Server (Recommended)
```bash
# Using Python
python -m http.server 8000

# Using Node.js
npx http-server

# Using PHP
php -S localhost:8000
```

Then open `http://localhost:8000` in your browser.

## Current Status

🟢 **Fully Functional with Mock Data**
- All UI components working
- Interactive file upload
- Mode selection
- Complete results visualization
- Responsive design

🟡 **Backend Integration Pending**
- Currently uses mock data
- Ready to connect to REST API
- API endpoints defined in backend

## Connecting to Backend

To connect this frontend to the Java Spring Boot backend:

1. **Update API endpoint** in `app.js`:
```javascript
// Replace mock data call with:
fetch('http://localhost:8080/api/analyze', {
    method: 'POST',
    body: formData
})
.then(response => response.json())
.then(data => displayResults(data));
```

2. **Enable CORS** in Spring Boot backend:
```java
@CrossOrigin(origins = "http://localhost:8000")
```

3. **Start backend server**:
```bash
cd ..
mvn spring-boot:run
```

## File Structure

```
frontend/
├── index.html      # Main HTML file
├── app.js          # JavaScript logic
└── README.md       # This file
```

## Features Demonstrated

### 1. Score Visualization
- Large composite score display
- Four sub-score cards with progress bars
- Color-coded interpretation

### 2. Skill Gap Analysis
- Green tags for existing skills
- Yellow tags for missing skills
- Gold tags for India-specific advantages

### 3. Growth Roadmap
- Timeline-based display
- Short/medium/long-term categorization
- Time estimates and impact descriptions

### 4. Resource Recommendations
- YouTube channels
- Certifications (Coursera, NPTEL, etc.)
- Project ideas
- Official documentation links

### 5. Recruiter Feedback
- Overall impression
- Strengths and weaknesses
- Actionable recommendations
- India market insights

## Customization

### Colors
Edit the CSS variables in `index.html`:
```css
/* Primary gradient */
background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);

/* Accent colors */
color: #667eea;
```

### Mock Data
Edit `mockAnalysisResult` in `app.js` to change the demo data.

## Browser Compatibility

✅ Chrome/Edge (latest)
✅ Firefox (latest)
✅ Safari (latest)
✅ Mobile browsers

## Next Steps

1. ✅ Static frontend complete
2. ⏳ Connect to backend API
3. ⏳ Add authentication
4. ⏳ Implement analysis history
5. ⏳ Add PDF report generation

## Screenshots

The interface includes:
- Clean, modern design
- Purple gradient theme
- Responsive layout
- Interactive elements
- Professional typography

## License

Proprietary - Part of Smart Resume Analyzer project
