package com.nimblix.Schoolprep.controller;


import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.nimblix.Schoolprep.dto.ApiResponse;
import com.nimblix.Schoolprep.dto.AttendanceDto;
import com.nimblix.Schoolprep.dto.FinanceDto;
import com.nimblix.Schoolprep.dto.MaintenanceDto;
import com.nimblix.Schoolprep.dto.StudentDto;
import com.nimblix.Schoolprep.service.AdminService;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;


    // Students Section    
    @PostMapping("/students")
    public ResponseEntity<ApiResponse<StudentDto>> addStudent(@RequestBody StudentDto studentDto) {
        try {
            StudentDto addedStudent = adminService.addStudent(studentDto);
            return ResponseEntity.ok(ApiResponse.<StudentDto>builder()
                    .status("Success")
                    .message("Student added successfully.")
                    .data(addedStudent)
                    .build());
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(ApiResponse.<StudentDto>builder()
                    .status("Error")
                    .message("Failed to add student: Duplicate roll number.")
                    .build());
        }
    }
    @PutMapping("/students/{id}")
    public ResponseEntity<ApiResponse<StudentDto>> updateStudent(
            @PathVariable Long id,
            @RequestBody StudentDto studentDto) {

        StudentDto updatedStudent = adminService.updateStudent(id, studentDto);
        return ResponseEntity.ok(ApiResponse.<StudentDto>builder()
                .status("Success")
                .message("Student details updated.")
                .data(updatedStudent)
                .build());
    }

//    @GetMapping("/students")
//    public ResponseEntity<ApiResponse<List<StudentDto>>> getAllStudents() {
//        List<StudentDto> students = adminService.getAllStudents();
//        return ResponseEntity.ok(ApiResponse.<List<StudentDto>>builder()
//                .status("Success")
//                .message("Students loaded successfully.")
//                .data(students)
//                .build());
//    }

    // Attendance Section
    @PostMapping("/attendance")
    public ResponseEntity<ApiResponse<AttendanceDto>> submitAttendance(
            @RequestBody AttendanceDto attendanceDto) {

        AttendanceDto submitted = adminService.submitAttendance(attendanceDto);
        return ResponseEntity.ok(ApiResponse.<AttendanceDto>builder()
                .status("Success")
                .message("Attendance submitted successfully.")
                .data(submitted)
                .build());
    }

    @GetMapping("/attendance/alerts")
    public ResponseEntity<ApiResponse<String>> getAttendanceAlerts() {
        String alertMessage = adminService.getLowAttendanceAlert();
        return ResponseEntity.ok(ApiResponse.<String>builder()
                .status("Warning")
                .message(alertMessage)
                .data(null)
                .build());
    }

    // Analytics Section
    @GetMapping("/analytics")
    public ResponseEntity<ApiResponse<Object>> refreshAnalytics() {
        Object analyticsData = adminService.getAnalytics();
        if (analyticsData == null) {
            return ResponseEntity.ok(ApiResponse.<Object>builder()
                    .status("Error")
                    .message("No data available for trends.")
                    .data(null)
                    .build());
        }
        return ResponseEntity.ok(ApiResponse.<Object>builder()
                .status("Success")
                .message("Analytics refreshed successfully.")
                .data(analyticsData)
                .build());
    }

    // Finances Section
    @PostMapping("/finances/payment")
    public ResponseEntity<ApiResponse<FinanceDto>> recordPayment(
            @RequestBody FinanceDto financeDto) {

        FinanceDto recorded = adminService.recordPayment(financeDto);
        return ResponseEntity.ok(ApiResponse.<FinanceDto>builder()
                .status("Success")
                .message("Fee payment recorded.")
                .data(recorded)
                .build());
    }

    @GetMapping("/finances/alerts")
    public ResponseEntity<ApiResponse<String>> getFinanceAlerts() {
        String alertMessage = adminService.getPendingFeesAlert();
        return ResponseEntity.ok(ApiResponse.<String>builder()
                .status("Warning")
                .message(alertMessage)
                .data(null)
                .build());
    }

    // Maintenance Section
    @PostMapping("/maintenance/schedule")
    public ResponseEntity<ApiResponse<MaintenanceDto>> scheduleMaintenance(
            @RequestBody MaintenanceDto maintenanceDto) {

        MaintenanceDto scheduled = adminService.scheduleMaintenance(maintenanceDto);
        return ResponseEntity.ok(ApiResponse.<MaintenanceDto>builder()
                .status("Success")
                .message("Maintenance scheduled for Bus #15.") // customize as needed
                .data(scheduled)
                .build());
    }

    @GetMapping("/maintenance/alerts")
    public ResponseEntity<ApiResponse<String>> getMaintenanceAlerts() {
        String alertMessage = adminService.getHighPriorityMaintenanceAlert();
        return ResponseEntity.ok(ApiResponse.<String>builder()
                .status("Warning")
                .message(alertMessage)
                .data(null)
                .build());
    }

    // Teachers/Drivers Section
    @PostMapping("/teachers/attendance")
    public ResponseEntity<ApiResponse<Void>> markTeacherAttendance(
            @RequestBody AttendanceDto attendanceDto) {

        adminService.markTeacherAttendance(attendanceDto);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .status("Success")
                .message("Teacher attendance marked.")
                .data(null)
                .build());
    }

    @PutMapping("/drivers/status/{id}")
    public ResponseEntity<ApiResponse<Void>> updateDriverStatus(
            @PathVariable Long id,
            @RequestBody String status) {

        adminService.updateDriverStatus(id, status);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .status("Success")
                .message("Driver status updated to On Duty.")
                .data(null)
                .build());
    }
}