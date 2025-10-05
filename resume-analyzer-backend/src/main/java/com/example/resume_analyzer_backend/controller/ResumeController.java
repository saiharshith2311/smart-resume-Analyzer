package com.example.resume_analyzer_backend.controller;

import com.example.resume_analyzer_backend.model.ResumeData;
import com.example.resume_analyzer_backend.repository.ResumeRepository;
import com.example.resume_analyzer_backend.service.ResumeService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/resume")
@CrossOrigin(origins = "http://localhost:3000")
public class ResumeController {

    private final ResumeRepository repository;
    private final ResumeService service;

    public ResumeController(ResumeRepository repository, ResumeService service) {
        this.repository = repository;
        this.service = service;
    }

    @PostMapping("/upload")
    public ResumeData upload(@RequestParam("file") MultipartFile file,
                             @RequestParam("jobDesc") String jobDesc) throws IOException {

        String resumeText = new String(file.getBytes());
        String matched = service.extractKeywords(resumeText, jobDesc);

        ResumeData data = new ResumeData();
        data.setFilename(file.getOriginalFilename());
        data.setExtractedText(resumeText);
        data.setMatchedKeywords(matched);
        return repository.save(data);
    }
}
