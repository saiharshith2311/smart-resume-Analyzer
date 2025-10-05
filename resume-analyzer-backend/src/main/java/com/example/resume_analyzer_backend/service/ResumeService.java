package com.example.resume_analyzer_backend.service;

import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ResumeService {

    public String extractKeywords(String resumeText, String jobDescription) {
        Set<String> resumeWords = new HashSet<>(Arrays.asList(resumeText.toLowerCase().split("\\W+")));
        Set<String> jobWords = new HashSet<>(Arrays.asList(jobDescription.toLowerCase().split("\\W+")));

        Set<String> matched = resumeWords.stream()
                .filter(jobWords::contains)
                .collect(Collectors.toSet());

        return String.join(", ", matched);
    }
}
