package com.nimblix.Schoolprep.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.nimblix.Schoolprep.dto.ApiResponse;
import com.nimblix.Schoolprep.service.FileService;

@RestController
@RequestMapping("/files")
public class FileController {

    @Autowired
    private FileService fileService;

    @PostMapping("/upload")
    public ResponseEntity<ApiResponse> uploadFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "assignmentId", required = false) Long assignmentId,
            @RequestParam(value = "type", required = false, defaultValue = "resource") String type) {
        try {
            // Validate file type (e.g., assignment or resource)
            String uploadType = type.equals("assignment") ? "assignment" : "resource";
            String fileUrl = fileService.uploadFile(file, uploadType, assignmentId);
            String message = uploadType.equals("assignment") ? 
                "Assignment submitted successfully." : 
                "Resource uploaded successfully.";
            return ResponseEntity.ok(ApiResponse.builder()
                    .status("Success")
                    .message(message)
                    .data(fileUrl)
                    .build());
        } catch (RuntimeException e) {
            String errorMessage = type.equals("assignment") ? 
                "Failed to submit assignment: " + e.getMessage() : 
                "Failed to upload resource: " + e.getMessage();
            return ResponseEntity.badRequest().body(ApiResponse.builder()
                    .status("Error")
                    .message(errorMessage)
                    .build());
        }
    }
}