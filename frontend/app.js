// Mock data for demonstration
const mockAnalysisResult = {
    scores: {
        keywordMatch: 72,
        formatting: 85,
        impactMetrics: 58,
        indiaRelevance: 45,
        composite: 68,
        interpretation: "Good",
        flags: [
            {
                category: "impact_metrics",
                message: "Add quantifiable achievements (numbers, percentages, metrics)",
                severity: "medium"
            },
            {
                category: "india_relevance",
                message: "Consider highlighting India-specific technical experience (UPI, ONDC, etc.)",
                severity: "low"
            }
        ]
    },
    skillGaps: {
        existingSkills: [
            { skill: "Java", category: "Programming Language", matchedRequirements: ["Required"] },
            { skill: "Spring Boot", category: "Framework", matchedRequirements: ["Required"] },
            { skill: "React", category: "Framework", matchedRequirements: ["Preferred"] },
            { skill: "Git", category: "Tool", matchedRequirements: ["Required"] }
        ],
        missingSkills: [
            { skill: "Docker", category: "Cloud/DevOps", priority: "High", requiredBy: ["Job Requirements (Required)"] },
            { skill: "Kubernetes", category: "Cloud/DevOps", priority: "High", requiredBy: ["Job Requirements (Required)"] },
            { skill: "AWS", category: "Cloud/DevOps", priority: "Medium", requiredBy: ["Job Requirements (Preferred)"] }
        ],
        indiaSpecificWins: [
            {
                technology: "UPI",
                description: "Unified Payments Interface - India's instant payment system",
                competitiveAdvantage: "Highly valued in Indian fintech and payment companies"
            }
        ]
    },
    feedback: {
        overallImpression: "Your resume shows strong technical foundation with good project experience. However, there's room for improvement in quantifying your achievements and highlighting India-specific technical expertise.",
        strengths: [
            "Clear resume structure with all essential sections",
            "Good mix of academic projects and internship experience",
            "Relevant technical skills for the target role",
            "Experience with modern frameworks like Spring Boot and React"
        ],
        weaknesses: [
            "Limited quantifiable metrics in project descriptions",
            "Missing key DevOps skills required for the role",
            "Could better highlight hackathon achievements",
            "India-specific technical experience not prominently featured"
        ],
        recommendations: [
            "Add specific numbers to achievements (e.g., 'Improved performance by 40%')",
            "Complete Docker and Kubernetes certifications within 3-4 weeks",
            "Build a portfolio project demonstrating cloud deployment",
            "Highlight any UPI/ONDC integration experience more prominently",
            "Quantify hackathon achievements (team size, users impacted, awards won)"
        ],
        indiaMarketObservations: [
            "Your IIT background is a strong advantage in the Indian tech market",
            "Consider adding experience with India Tech Stack (UPI, ONDC, DigiLocker)",
            "Hackathon participation is valued - make it more prominent",
            "Service-based companies value your Spring Boot experience"
        ],
        tone: "constructive"
    },
    roadmap: {
        shortTerm: [
            {
                task: "Add quantifiable metrics to top 3 achievements (numbers, percentages, outcomes)",
                timeEstimate: "1-2 hours",
                impact: "Improve impact metrics score by 10-15 points",
                priority: 1
            },
            {
                task: "Update skills section with keywords from target job descriptions",
                timeEstimate: "1 hour",
                impact: "Improve keyword match score by 10-20 points",
                priority: 2
            }
        ],
        mediumTerm: [
            {
                task: "Complete Docker certification course",
                timeEstimate: "3-4 weeks",
                impact: "Add critical required skill to resume",
                priority: 1
            },
            {
                task: "Complete Kubernetes basics course",
                timeEstimate: "3-4 weeks",
                impact: "Add critical required skill to resume",
                priority: 2
            }
        ],
        longTerm: [
            {
                task: "Build portfolio project demonstrating Docker proficiency",
                timeEstimate: "5-6 weeks",
                impact: "Demonstrate practical skill application",
                priority: 1
            },
            {
                task: "Build project using India Tech Stack (UPI payment integration or ONDC API)",
                timeEstimate: "4-5 weeks",
                impact: "Gain competitive advantage in Indian tech market",
                priority: 2
            }
        ]
    },
    resources: {
        skill: "Docker",
        youtubeChannels: [
            {
                name: "TechWorld with Nana",
                url: "https://youtube.com/@TechWorldwithNana",
                description: "Docker and Kubernetes tutorials"
            },
            {
                name: "freeCodeCamp",
                url: "https://youtube.com/@freecodecamp",
                description: "Comprehensive Docker course"
            }
        ],
        certifications: [
            {
                name: "Docker Essentials",
                provider: "Coursera",
                url: "https://coursera.org",
                cost: "Free",
                duration: "4 weeks"
            },
            {
                name: "Docker for Developers",
                provider: "Udemy",
                url: "https://udemy.com",
                cost: "₹499",
                duration: "6 weeks"
            }
        ],
        projectIdeas: [
            {
                title: "Containerized Microservices Application",
                description: "Build a multi-container application with Docker Compose",
                difficulty: "Intermediate",
                technologies: ["Docker", "Docker Compose", "Spring Boot", "React"]
            },
            {
                title: "CI/CD Pipeline with Docker",
                description: "Create automated deployment pipeline using Docker",
                difficulty: "Advanced",
                technologies: ["Docker", "Jenkins", "GitHub Actions"]
            }
        ],
        documentation: [
            {
                title: "Docker Official Docs",
                url: "https://docs.docker.com/",
                type: "Official"
            }
        ]
    }
};

// DOM Elements
const uploadBox = document.getElementById('uploadBox');
const fileInput = document.getElementById('fileInput');
const fileName = document.getElementById('fileName');
const analyzeBtn = document.getElementById('analyzeBtn');
const resultsSection = document.getElementById('resultsSection');
const modeButtons = document.querySelectorAll('.mode-btn');

let selectedFile = null;
let selectedMode = 'job';

// File upload handling
uploadBox.addEventListener('click', () => fileInput.click());

uploadBox.addEventListener('dragover', (e) => {
    e.preventDefault();
    uploadBox.classList.add('dragover');
});

uploadBox.addEventListener('dragleave', () => {
    uploadBox.classList.remove('dragover');
});

uploadBox.addEventListener('drop', (e) => {
    e.preventDefault();
    uploadBox.classList.remove('dragover');
    
    const files = e.dataTransfer.files;
    if (files.length > 0) {
        handleFileSelect(files[0]);
    }
});

fileInput.addEventListener('change', (e) => {
    if (e.target.files.length > 0) {
        handleFileSelect(e.target.files[0]);
    }
});

function handleFileSelect(file) {
    const validTypes = ['application/pdf', 'application/vnd.openxmlformats-officedocument.wordprocessingml.document'];
    
    if (!validTypes.includes(file.type)) {
        alert('Please upload a PDF or DOCX file');
        return;
    }
    
    selectedFile = file;
    fileName.textContent = `✓ ${file.name}`;
    analyzeBtn.disabled = false;
}

// Mode selection
modeButtons.forEach(btn => {
    btn.addEventListener('click', () => {
        modeButtons.forEach(b => b.classList.remove('active'));
        btn.classList.add('active');
        selectedMode = btn.dataset.mode;
    });
});

// Analyze button
analyzeBtn.addEventListener('click', () => {
    if (!selectedFile) {
        alert('Please upload a resume first');
        return;
    }
    
    // Show loading state
    analyzeBtn.textContent = '⏳ Analyzing...';
    analyzeBtn.disabled = true;
    
    // Simulate API call with mock data
    setTimeout(() => {
        displayResults(mockAnalysisResult);
        analyzeBtn.textContent = '🔍 Analyze Resume';
        analyzeBtn.disabled = false;
        
        // Scroll to results
        resultsSection.scrollIntoView({ behavior: 'smooth' });
    }, 2000);
});

function displayResults(data) {
    const html = `
        <div class="score-overview">
            <h2>Your Resume Score</h2>
            <div class="composite-score">${data.scores.composite}</div>
            <div class="score-interpretation">${data.scores.interpretation}</div>
        </div>

        <div class="score-grid">
            <div class="score-card">
                <h3>Keyword Match</h3>
                <div class="score-value">${data.scores.keywordMatch}</div>
                <div class="progress-bar">
                    <div class="progress-fill" style="width: ${data.scores.keywordMatch}%"></div>
                </div>
            </div>
            <div class="score-card">
                <h3>Formatting</h3>
                <div class="score-value">${data.scores.formatting}</div>
                <div class="progress-bar">
                    <div class="progress-fill" style="width: ${data.scores.formatting}%"></div>
                </div>
            </div>
            <div class="score-card">
                <h3>Impact Metrics</h3>
                <div class="score-value">${data.scores.impactMetrics}</div>
                <div class="progress-bar">
                    <div class="progress-fill" style="width: ${data.scores.impactMetrics}%"></div>
                </div>
            </div>
            <div class="score-card">
                <h3>India Relevance</h3>
                <div class="score-value">${data.scores.indiaRelevance}</div>
                <div class="progress-bar">
                    <div class="progress-fill" style="width: ${data.scores.indiaRelevance}%"></div>
                </div>
            </div>
        </div>

        ${data.scores.flags.length > 0 ? `
        <div class="section">
            <h2>⚠️ Areas Requiring Attention</h2>
            ${data.scores.flags.map(flag => `
                <div class="feedback-box">
                    <strong>${flag.category.replace('_', ' ').toUpperCase()}:</strong> ${flag.message}
                </div>
            `).join('')}
        </div>
        ` : ''}

        <div class="section">
            <h2>💪 Strengths</h2>
            <ul style="padding-left: 20px;">
                ${data.feedback.strengths.map(s => `<li style="margin-bottom: 10px;">${s}</li>`).join('')}
            </ul>
        </div>

        <div class="section">
            <h2>🎯 Areas for Improvement</h2>
            <ul style="padding-left: 20px;">
                ${data.feedback.weaknesses.map(w => `<li style="margin-bottom: 10px;">${w}</li>`).join('')}
            </ul>
        </div>

        <div class="section">
            <h2>📊 Skill Gap Analysis</h2>
            
            <h3 style="margin-top: 20px; color: #155724;">✓ Existing Skills</h3>
            <div class="skill-tags">
                ${data.skillGaps.existingSkills.map(s => `
                    <span class="skill-tag skill-existing">${s.skill}</span>
                `).join('')}
            </div>

            <h3 style="margin-top: 20px; color: #856404;">⚠ Missing Skills</h3>
            <div class="skill-tags">
                ${data.skillGaps.missingSkills.map(s => `
                    <span class="skill-tag skill-missing">${s.skill} (${s.priority})</span>
                `).join('')}
            </div>

            ${data.skillGaps.indiaSpecificWins.length > 0 ? `
            <h3 style="margin-top: 20px; color: #333;">🌟 India-Specific Advantages</h3>
            <div class="skill-tags">
                ${data.skillGaps.indiaSpecificWins.map(w => `
                    <span class="skill-tag skill-india">${w.technology}</span>
                `).join('')}
            </div>
            ${data.skillGaps.indiaSpecificWins.map(w => `
                <div class="feedback-box" style="margin-top: 10px;">
                    <strong>${w.technology}:</strong> ${w.description}<br>
                    <em>${w.competitiveAdvantage}</em>
                </div>
            `).join('')}
            ` : ''}
        </div>

        <div class="section">
            <h2>🗺️ Your Growth Roadmap</h2>
            
            <h3 style="margin-top: 20px;">Short-term (1-2 weeks)</h3>
            <div class="roadmap-timeline">
                ${data.roadmap.shortTerm.map(item => `
                    <div class="roadmap-item">
                        <h4>${item.task}</h4>
                        <p><strong>Time:</strong> ${item.timeEstimate}</p>
                        <p><strong>Impact:</strong> ${item.impact}</p>
                    </div>
                `).join('')}
            </div>

            <h3 style="margin-top: 20px;">Medium-term (3-4 weeks)</h3>
            <div class="roadmap-timeline">
                ${data.roadmap.mediumTerm.map(item => `
                    <div class="roadmap-item">
                        <h4>${item.task}</h4>
                        <p><strong>Time:</strong> ${item.timeEstimate}</p>
                        <p><strong>Impact:</strong> ${item.impact}</p>
                    </div>
                `).join('')}
            </div>

            <h3 style="margin-top: 20px;">Long-term (5-6 weeks)</h3>
            <div class="roadmap-timeline">
                ${data.roadmap.longTerm.map(item => `
                    <div class="roadmap-item">
                        <h4>${item.task}</h4>
                        <p><strong>Time:</strong> ${item.timeEstimate}</p>
                        <p><strong>Impact:</strong> ${item.impact}</p>
                    </div>
                `).join('')}
            </div>
        </div>

        <div class="section">
            <h2>📚 Recommended Resources</h2>
            <div class="resource-grid">
                <div class="resource-card">
                    <h4>🎥 YouTube Channels</h4>
                    ${data.resources.youtubeChannels.map(ch => `
                        <a href="${ch.url}" target="_blank" class="resource-link">
                            ${ch.name}<br>
                            <small>${ch.description}</small>
                        </a>
                    `).join('')}
                </div>

                <div class="resource-card">
                    <h4>🎓 Certifications</h4>
                    ${data.resources.certifications.map(cert => `
                        <a href="${cert.url}" target="_blank" class="resource-link">
                            ${cert.name}<br>
                            <small>${cert.provider} - ${cert.cost} - ${cert.duration}</small>
                        </a>
                    `).join('')}
                </div>

                <div class="resource-card">
                    <h4>💡 Project Ideas</h4>
                    ${data.resources.projectIdeas.map(proj => `
                        <div class="resource-link" style="cursor: default;">
                            <strong>${proj.title}</strong><br>
                            <small>${proj.description}</small><br>
                            <small><em>Difficulty: ${proj.difficulty}</em></small>
                        </div>
                    `).join('')}
                </div>
            </div>
        </div>

        <div class="section">
            <h2>💬 Recruiter Feedback</h2>
            <div class="feedback-box">
                <p style="font-style: italic; margin-bottom: 15px;">"${data.feedback.overallImpression}"</p>
                
                <h4 style="margin-top: 20px;">Recommendations:</h4>
                <ul style="padding-left: 20px; margin-top: 10px;">
                    ${data.feedback.recommendations.map(r => `<li style="margin-bottom: 8px;">${r}</li>`).join('')}
                </ul>

                <h4 style="margin-top: 20px;">India Market Insights:</h4>
                <ul style="padding-left: 20px; margin-top: 10px;">
                    ${data.feedback.indiaMarketObservations.map(o => `<li style="margin-bottom: 8px;">${o}</li>`).join('')}
                </ul>
            </div>
        </div>
    `;
    
    resultsSection.innerHTML = html;
    resultsSection.classList.add('show');
}
