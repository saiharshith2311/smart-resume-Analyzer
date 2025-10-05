package com.example.resume_analyzer_backend.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResumeData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String filename;

    @Column(length = 5000)
    private String extractedText;

    @Column(length = 2000)
    private String matchedKeywords;
}
