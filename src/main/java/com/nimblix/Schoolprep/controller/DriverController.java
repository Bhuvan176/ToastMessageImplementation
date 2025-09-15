package com.nimblix.Schoolprep.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.nimblix.Schoolprep.dto.AnnouncementDto;
import com.nimblix.Schoolprep.dto.ApiResponse;
import com.nimblix.Schoolprep.dto.AttendanceDto;
import com.nimblix.Schoolprep.dto.FuelLogDto;
import com.nimblix.Schoolprep.dto.MaintenanceDto;
import com.nimblix.Schoolprep.dto.SafetyChecklistDto;
import com.nimblix.Schoolprep.service.DriverService;

import java.util.List;

@RestController
@RequestMapping("/driver")
public class DriverController {

    @Autowired
    private DriverService driverService;

    // Overview Section
    @GetMapping("/overview")
    public ResponseEntity<ApiResponse> getDashboardOverview() {
        Object overviewData = driverService.getDashboardOverview();
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Info")
                .message("Driver dashboard loaded.")
                .data(overviewData)
                .build());
    }

    @GetMapping("/vehicle/status")
    public ResponseEntity<ApiResponse> refreshVehicleStatus() {
        Object statusData = driverService.refreshVehicleStatus();
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Success")
                .message("Vehicle status refreshed.")
                .data(statusData)
                .build());
    }

    // My Vehicle Section
    @GetMapping("/vehicle/health")
    public ResponseEntity<ApiResponse> checkEngineHealth() {
        Object healthData = driverService.checkEngineHealth();
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Success")
                .message("Engine health checked: Excellent.")
                .data(healthData)
                .build());
    }

    @GetMapping("/vehicle/service")
    public ResponseEntity<ApiResponse> getServiceDueAlert() {
        String alertMessage = driverService.getServiceDueAlert();
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Warning")
                .message(alertMessage) // e.g., "Next service due tomorrow."
                .data(null)
                .build());
    }

    // Maintenance Section
    @PostMapping("/maintenance")
    public ResponseEntity<ApiResponse> logMaintenance(@RequestBody MaintenanceDto maintenanceDto) {
        MaintenanceDto logged = driverService.logMaintenance(maintenanceDto);
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Success")
                .message("Maintenance logged successfully.")
                .data(logged)
                .build());
    }

    @GetMapping("/maintenance/overdue")
    public ResponseEntity<ApiResponse> getMaintenanceOverdueAlert() {
        String alertMessage = driverService.getMaintenanceOverdueAlert();
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Warning")
                .message(alertMessage) // e.g., "Maintenance overdue: Schedule now."
                .data(null)
                .build());
    }

    // Routes Section
    @GetMapping("/routes")
    public ResponseEntity<ApiResponse> getAssignedRoute() {
        Object routeData = driverService.getAssignedRoute();
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Success")
                .message("Route assigned: Bus 15A.")
                .data(routeData)
                .build());
    }

    // Fuel & Costs Section
    @PostMapping("/fuel")
    public ResponseEntity<ApiResponse> updateFuelLog(@RequestBody FuelLogDto fuelLogDto) {
        FuelLogDto logged = driverService.updateFuelLog(fuelLogDto);
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Success")
                .message("Fuel log updated: 186 km today.")
                .data(logged)
                .build());
    }

    @GetMapping("/fuel/alerts")
    public ResponseEntity<ApiResponse> getFuelLevelAlert() {
        String alertMessage = driverService.getFuelLevelAlert();
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Warning")
                .message(alertMessage) // e.g., "Fuel level low: 75% remaining."
                .data(null)
                .build());
    }

    // Safety Section
    @PostMapping("/safety/checklist")
    public ResponseEntity<ApiResponse> submitSafetyChecklist(@RequestBody SafetyChecklistDto checklistsDto) {
        driverService.submitSafetyChecklist(checklistsDto);
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Success")
                .message("Safety checklist completed.")
                .data(null)
                .build());
    }

    // Reports Section
    @GetMapping("/reports")
    public ResponseEntity<ApiResponse> generateTripReport() {
        Object reportData = driverService.generateTripReport();
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Success")
                .message("Trip report generated: 8/8 completed.")
                .data(reportData)
                .build());
    }

    // Announcements Section
    @GetMapping("/announcements")
    public ResponseEntity<ApiResponse> viewAnnouncements() {
        List<AnnouncementDto> announcements = driverService.getAnnouncements();
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Info")
                .message("Shift schedule updated.")
                .data(announcements)
                .build());
    }

    // Attendance Section
    @PostMapping("/attendance")
    public ResponseEntity<ApiResponse> markAttendance(@RequestBody AttendanceDto attendanceDto) {
        driverService.markAttendance(attendanceDto);
        return ResponseEntity.ok(ApiResponse.builder()
                .status("Success")
                .message("Attendance marked: Present.")
                .data(null)
                .build());
    }
}