package com.nimblix.Schoolprep.service;


import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.nimblix.Schoolprep.entity.Assignment;
import com.nimblix.Schoolprep.exception.ResourceNotFoundException;
import com.nimblix.Schoolprep.repository.AssignmentRepository;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Service
public class FileService {

    private static final String UPLOAD_DIR = "uploads/";
    private static final long MAX_FILE_SIZE = 5 * 1024 * 1024; // 5MB
    private static final List<String> ALLOWED_EXTENSIONS = Arrays.asList("pdf", "jpg", "jpeg", "png");

    @Autowired
    private AssignmentRepository assignmentRepository;

    public String uploadFile(MultipartFile file, String type, Long assignmentId) {
        // Validate file
        if (file.isEmpty()) {
            throw new RuntimeException("File is empty.");
        }
        if (file.getSize() > MAX_FILE_SIZE) {
            throw new RuntimeException("File too large.");
        }

        // Validate file extension
        String originalFilename = file.getOriginalFilename();
        String extension = originalFilename != null ? 
            originalFilename.substring(originalFilename.lastIndexOf(".") + 1).toLowerCase() : "";
        if (!ALLOWED_EXTENSIONS.contains(extension)) {
            throw new RuntimeException("Invalid file type. Allowed: " + ALLOWED_EXTENSIONS);
        }

        // Generate unique filename
        String fileName = UUID.randomUUID() + "." + extension;
        Path filePath = Paths.get(UPLOAD_DIR, fileName);

        try {
            // Ensure upload directory exists
            Files.createDirectories(filePath.getParent());
            // Save file to disk
            Files.copy(file.getInputStream(), filePath);

            // If assignment, update assignment record
            if ("assignment".equals(type) && assignmentId != null) {
                Assignment assignment = assignmentRepository.findById(assignmentId)
                        .orElseThrow(() -> new ResourceNotFoundException("Assignment not found"));
                assignment.setSubmitted(filePath.toString());
                assignmentRepository.save(assignment);
            }

            return filePath.toString();
        } catch (IOException e) {
            throw new RuntimeException("Failed to save file: " + e.getMessage());
        }
    }

}