package com.example.resume_analyzer_backend.repository;

import com.example.resume_analyzer_backend.model.ResumeData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResumeRepository extends JpaRepository<ResumeData, Long> {}
