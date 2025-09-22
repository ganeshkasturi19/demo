package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class TriageService {
    public String triagePhq9(int totalScore) {
        if (totalScore >= 20) return "severe";
        if (totalScore >= 15) return "moderately_severe";
        if (totalScore >= 10) return "moderate";
        if (totalScore >= 5) return "mild";
        return "minimal";
    }
}