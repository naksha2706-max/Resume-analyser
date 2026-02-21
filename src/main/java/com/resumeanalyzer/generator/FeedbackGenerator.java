package com.resumeanalyzer.generator;

import com.resumeanalyzer.model.AnalysisMode;
import com.resumeanalyzer.model.AnalysisResult;
import com.resumeanalyzer.model.FeedbackReport;
import com.resumeanalyzer.model.ResumeData;

public interface FeedbackGenerator {
    FeedbackReport generateFeedback(ResumeData resume, AnalysisResult analysis, AnalysisMode mode);
}
