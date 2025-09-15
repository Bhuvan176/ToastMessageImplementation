package com.nimblix.Schoolprep.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.nimblix.Schoolprep.dto.ApiResponse;
import com.nimblix.Schoolprep.dto.AssignmentDto;
import com.nimblix.Schoolprep.dto.AttendanceDto;
import com.nimblix.Schoolprep.dto.GradeDto;
import com.nimblix.Schoolprep.dto.McqTestDto;
import com.nimblix.Schoolprep.dto.StudentDto;
import com.nimblix.Schoolprep.service.StaffService;

import java.util.List;

@RestController
@RequestMapping("/staff")
public class StaffController {

    @Autowired
    private StaffService staffService;

    // Overview Section
    @GetMapping("/overview")
    public ResponseEntity<ApiResponse> getDashboardOverview() {
        Object overviewData = staffService.getDashboardOverview();
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Info")
                .message("Dashboard overview loaded.")
                .data(overviewData)
                .build());
    }

    @GetMapping("/schedule/today")
    public ResponseEntity<ApiResponse> refreshTodaySchedule() {
        Object scheduleData = staffService.refreshTodaySchedule();
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Success")
                .message("Today's schedule updated.")
                .data(scheduleData)
                .build());
    }

    // Mark Attendance Section
    @PostMapping("/attendance")
    public ResponseEntity<ApiResponse> markAttendance(@RequestBody AttendanceDto attendanceDto) {
        try {
            AttendanceDto marked = staffService.markAttendance(attendanceDto);
            return ResponseEntity.ok(ApiResponse.builder()
                    .status("Success")
                    .message("Attendance marked for Class 10-A.")
                    .data(marked)
                    .build());
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(ApiResponse.builder()
                    .status("Error")
                    .message("Attendance marking failed: Missing students.")
                    .build());
        }
    }

    // Grades Section
    @PostMapping("/grades")
    public ResponseEntity<ApiResponse> submitGrades(@RequestBody List<GradeDto> gradeDtos) {
        staffService.submitGrades(gradeDtos);
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Success")
                .message("Grades submitted for 12 assignments.")
                .data(null)
                .build());
    }

    @PutMapping("/grades")
    public ResponseEntity<ApiResponse> updateGrades(@RequestBody List<GradeDto> gradeDtos) {
        staffService.updateGrades(gradeDtos);
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Success")
                .message("Grades updated successfully.")
                .data(null)
                .build());
    }

    @GetMapping("/grades/pending")
    public ResponseEntity<ApiResponse> getPendingReviews() {
        String pendingMessage = staffService.getPendingReviewsAlert();
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Warning")
                .message(pendingMessage) // e.g., "Pending reviews: 12 assignments to grade."
                .data(null)
                .build());
    }

    // Assignments Section
    @PostMapping("/assignments")
    public ResponseEntity<ApiResponse> createAssignment(@RequestBody AssignmentDto assignmentDto) {
        AssignmentDto created = staffService.createAssignment(assignmentDto);
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Success")
                .message("Assignment assigned to class.")
                .data(created)
                .build());
    }

    @PostMapping("/assignments/grade")
    public ResponseEntity<ApiResponse> gradeAssignment(@RequestBody AssignmentDto assignmentDto) {
        staffService.gradeAssignment(assignmentDto);
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Success")
                .message("Assignment graded and feedback sent.")
                .data(null)
                .build());
    }

    // MCQ Tests Section
    @PostMapping("/mcq-tests")
    public ResponseEntity<ApiResponse> createMcqTest(@RequestBody McqTestDto mcqTestDto) {
        McqTestDto created = staffService.createMcqTest(mcqTestDto);
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Success")
                .message("MCQ test created successfully.")
                .data(created)
                .build());
    }

    @PostMapping("/mcq-tests/publish")
    public ResponseEntity<ApiResponse> publishTestResults(@RequestBody McqTestDto mcqTestDto) {
        staffService.publishTestResults(mcqTestDto);
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Success")
                .message("Test results published.")
                .data(null)
                .build());
    }

    // My Students Section
    @PostMapping("/students/add")
    public ResponseEntity<ApiResponse> addStudentToClass(@RequestBody StudentDto studentDto) {
        staffService.addStudentToClass(studentDto);
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Success")
                .message("Student added to your class.")
                .data(null)
                .build());
    }

    @GetMapping("/students/report/{studentId}")
    public ResponseEntity<ApiResponse> generateStudentReport(@PathVariable Long studentId) {
        Object reportData = staffService.generateStudentReport(studentId);
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Success")
                .message("Student performance report generated.")
                .data(reportData)
                .build());
    }

    // My Schedule Section
    @GetMapping("/schedule")
    public ResponseEntity<ApiResponse> viewSchedule() {
        Object scheduleData = staffService.viewSchedule();
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Info")
                .message("Schedule viewed: 3 completed, 3 upcoming.")
                .data(scheduleData)
                .build());
    }

    // Resources/Performance Section
    @PostMapping("/resources/upload")
    public ResponseEntity<ApiResponse> uploadResource(@RequestBody String resourceUrl) { // Or use MultipartFile for actual upload
        staffService.uploadResource(resourceUrl);
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Success")
                .message("Resource uploaded successfully.")
                .data(null)
                .build());
    }

    @GetMapping("/performance")
    public ResponseEntity<ApiResponse> loadPerformanceAnalytics() {
        Object analyticsData = staffService.loadPerformanceAnalytics();
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Info")
                .message("Performance analytics loaded.")
                .data(analyticsData)
                .build());
    }
}