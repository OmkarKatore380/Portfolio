package com.example.Portfolio.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

/**
 * Handles saving uploaded image/video files to the local uploads directory.
 * Files are served at the /uploads/** URL path via WebMvcConfig.
 */
@Service
public class FileUploadService {

    /** Upload directory from application.properties (default: ./uploads/) */
    @Value("${portfolio.upload.dir}")
    private String uploadDir;

    /**
     * Saves a multipart file to disk and returns the generated filename.
     *
     * @param file the uploaded MultipartFile
     * @return the filename used to reference the file (e.g., "abc123.jpg")
     * @throws IOException if write fails
     */
    public String saveFile(MultipartFile file) throws IOException {
        // Ensure the upload directory exists
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        // Generate a unique filename to avoid collisions
        String originalFilename = file.getOriginalFilename();
        String extension = "";
        if (originalFilename != null && originalFilename.contains(".")) {
            extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        }
        String uniqueFilename = UUID.randomUUID().toString() + extension;

        // Write file to disk
        Path targetPath = uploadPath.resolve(uniqueFilename);
        Files.copy(file.getInputStream(), targetPath);

        return uniqueFilename;
    }

    /**
     * Deletes a file from the upload directory.
     *
     * @param filename the filename to delete
     */
    public void deleteFile(String filename) {
        if (filename == null || filename.isBlank()) return;
        try {
            Path filePath = Paths.get(uploadDir).resolve(filename);
            Files.deleteIfExists(filePath);
        } catch (IOException e) {
            // Log but don't crash — file may already be gone
            System.err.println("Warning: Could not delete file: " + filename);
        }
    }
}