package com.nimblix.Schoolprep.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.nimblix.Schoolprep.dto.AnnouncementDto;
import com.nimblix.Schoolprep.dto.ApiResponse;
import com.nimblix.Schoolprep.dto.ExamDto;
import com.nimblix.Schoolprep.dto.StudentDto;
import com.nimblix.Schoolprep.service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Quick Actions Section
    @GetMapping("/schedule")
    public ResponseEntity<ApiResponse> getTodaySchedule() {
        Object scheduleData = studentService.getTodaySchedule();
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Info")
                .message("Today's schedule loaded: 3 classes.")
                .data(scheduleData)
                .build());
    }

    @GetMapping("/bus-tracking")
    public ResponseEntity<ApiResponse> getBusTracking() {
        String eta = studentService.getBusTrackingEta();
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Info")
                .message("Bus tracking updated: ETA 15 minutes.")
                .data(eta)
                .build());
    }

    @PostMapping("/assignments/submit")
    public ResponseEntity<ApiResponse> submitAssignment(@RequestParam("file") MultipartFile file, @RequestParam Long assignmentId) {
        try {
            studentService.submitAssignment(assignmentId, file);
            return ResponseEntity.ok(ApiResponse.builder()
                    .status("Success")
                    .message("Assignment submitted successfully.")
                    .data(null)
                    .build());
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(ApiResponse.builder()
                    .status("Error")
                    .message("Failed to submit assignment: File too large.")
                    .build());
        }
    }

    // Classes Section
    @GetMapping("/classes/{classId}")
    public ResponseEntity<ApiResponse> viewClassDetails(@PathVariable Long classId) {
        Object classDetails = studentService.getClassDetails(classId);
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Info")
                .message("Class details viewed: Mathematics with Mrs. Sharma.")
                .data(classDetails)
                .build());
    }

    @GetMapping("/homework")
    public ResponseEntity<ApiResponse> getHomeworkReminders() {
        String reminderMessage = studentService.getHomeworkReminders();
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Warning")
                .message(reminderMessage) // e.g., "Homework reminder: 2 pending assignments."
                .data(null)
                .build());
    }

    // Exams Section
    @GetMapping("/exams")
    public ResponseEntity<ApiResponse> getExamSchedule() {
        List<ExamDto> exams = studentService.getExamSchedule();
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Info")
                .message("Exam scheduled: March 25.")
                .data(exams)
                .build());
    }

    @GetMapping("/exams/results")
    public ResponseEntity<ApiResponse> getExamResults() {
        Object results = studentService.getExamResults();
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Success")
                .message("Exam results updated.")
                .data(results)
                .build());
    }

    // Transportation Section
    @GetMapping("/transportation")
    public ResponseEntity<ApiResponse> getRouteUpdate() {
        Object routeData = studentService.getRouteUpdate();
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Success")
                .message("Route updated: Bus 15A arriving in 15 min.")
                .data(routeData)
                .build());
    }

    @GetMapping("/transportation/alerts")
    public ResponseEntity<ApiResponse> getBusDelayAlert() {
        String alertMessage = studentService.getBusDelayAlert();
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Warning")
                .message(alertMessage) // e.g., "Bus delayed: Check for updates."
                .data(null)
                .build());
    }

    // Announcements Section
    @GetMapping("/announcements")
    public ResponseEntity<ApiResponse> viewAnnouncements() {
        List<AnnouncementDto> announcements = studentService.getAnnouncements();
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Info")
                .message("Announcement read: Annual Sports Day.")
                .data(announcements)
                .build());
    }

    // Profile/Actions Section
    @PutMapping("/profile")
    public ResponseEntity<ApiResponse> updateProfile(@RequestBody StudentDto studentDto) {
        StudentDto updated = studentService.updateProfile(studentDto);
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Success")
                .message("Profile updated successfully.")
                .data(updated)
                .build());
    }
}
