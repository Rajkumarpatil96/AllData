package com.example.secureupload.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;

@Entity
@Data
public class UploadedFile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String originalFilename;
    private String storedFilename; // randomized
    private String contentType;
    private Long size;
    private String uploadedBy;
    private Instant uploadedAt;
    private String fileHash; // SHA256
    private String note;
}
