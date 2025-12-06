package com.example.secureupload.service;

import com.example.secureupload.entity.UploadedFile;
import com.example.secureupload.repository.FileRepository;
import com.example.secureupload.util.AesUtil;
import com.example.secureupload.util.FileUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.PostConstruct;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Instant;
import java.util.UUID;

@Service
public class FileService {

    private final FileRepository fileRepository;

    @Value("${app.upload-dir}")
    private String uploadDir;

    @Value("${app.aes-secret}")
    private String aesSecret;

    public FileService(FileRepository fileRepository) {
        this.fileRepository = fileRepository;
    }

    @PostConstruct
    public void init() throws Exception {
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();
    }

    public UploadedFile store(MultipartFile multipartFile, String uploadedBy) throws Exception {
        // 1. Validate size
        if (multipartFile.getSize() > 5L * 1024 * 1024) throw new RuntimeException("File too large");

        // 2. Validate content type
        String ct = multipartFile.getContentType();
        if (ct == null) ct = "application/octet-stream";
        // allowed types (example)
        if (!ct.equals("text/plain") && !ct.equals("application/sql") && !ct.equals("application/octet-stream")) {
            throw new RuntimeException("Invalid file type");
        }

        // 3. Read bytes and scan (hook) - For production hook ClamAV here
        byte[] bytes = multipartFile.getBytes();

        // 4. compute hash
        String hash = FileUtils.sha256Hex(bytes);

        // 5. encrypt bytes with AES
        byte[] keyBytes = aesSecret.getBytes(); // should be a properly derived 32-byte key
        byte[] cipherWithIv = AesUtil.encrypt(keyBytes, bytes);

        // 6. store to disk with random name
        String storedName = UUID.randomUUID().toString() + ".enc";
        Path target = Path.of(uploadDir).resolve(storedName);
        Files.write(target, cipherWithIv, StandardOpenOption.CREATE_NEW);

        // 7. persist metadata
        UploadedFile meta = new UploadedFile();
        meta.setOriginalFilename(FileUtils.sanitizeFilename(multipartFile.getOriginalFilename()));
        meta.setStoredFilename(storedName);
        meta.setContentType(ct);
        meta.setSize((long) cipherWithIv.length);
        meta.setUploadedBy(uploadedBy);
        meta.setUploadedAt(Instant.now());
        meta.setFileHash(hash);
        meta.setNote("Encrypted at rest");
        return fileRepository.save(meta);
    }

    public byte[] loadDecrypted(Long id) throws Exception {
        var meta = fileRepository.findById(id).orElseThrow(() -> new RuntimeException("File not found"));
        Path p = Path.of(uploadDir).resolve(meta.getStoredFilename());
        byte[] cipherWithIv = Files.readAllBytes(p);
        return AesUtil.decrypt(aesSecret.getBytes(), cipherWithIv);
    }

    public UploadedFile getMetadata(Long id) {
        return fileRepository.findById(id).orElseThrow(() -> new RuntimeException("File not found"));
    }
}
