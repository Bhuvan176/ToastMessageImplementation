package com.nimblix.Schoolprep.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.nimblix.Schoolprep.dto.AnnouncementDto;
import com.nimblix.Schoolprep.dto.AttendanceDto;
import com.nimblix.Schoolprep.dto.FuelLogDto;
import com.nimblix.Schoolprep.dto.MaintenanceDto;
import com.nimblix.Schoolprep.dto.SafetyChecklistDto;
import com.nimblix.Schoolprep.entity.Announcement;
import com.nimblix.Schoolprep.entity.Attendance;
import com.nimblix.Schoolprep.entity.Driver;
import com.nimblix.Schoolprep.entity.FuelLog;
import com.nimblix.Schoolprep.entity.Maintenance;
import com.nimblix.Schoolprep.entity.SafetyChecklist;
import com.nimblix.Schoolprep.exception.ResourceNotFoundException;
import com.nimblix.Schoolprep.repository.AnnouncementRepository;
import com.nimblix.Schoolprep.repository.AttendanceRepository;
import com.nimblix.Schoolprep.repository.DriverRepository;
import com.nimblix.Schoolprep.repository.FuelLogRepository;
import com.nimblix.Schoolprep.repository.MaintenanceRepository;
import com.nimblix.Schoolprep.repository.SafetyChecklistRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DriverService {

    @Autowired
    private DriverRepository driverRepository;

    @Autowired
    private MaintenanceRepository maintenanceRepository;

    @Autowired
    private FuelLogRepository fuelLogRepository;

    @Autowired
    private SafetyChecklistRepository safetyChecklistRepository;

    @Autowired
    private AnnouncementRepository announcementRepository;

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private ModelMapper modelMapper;

    // Overview
    public Object getDashboardOverview() {
        // Placeholder: Fetch overview data (e.g., driver stats, vehicle summary)
        return "Overview data";
    }

    public Object refreshVehicleStatus() {
        // Placeholder: Fetch vehicle status (e.g., from IoT or DB)
        return "Vehicle status data";
    }

    // My Vehicle
    public Object checkEngineHealth() {
        // Placeholder: Fetch engine diagnostics
        return "Engine health: Excellent";
    }

    public String getServiceDueAlert() {
        // Placeholder: Check service schedule
        return "Next service due tomorrow.";
    }

    // Maintenance
    public MaintenanceDto logMaintenance(MaintenanceDto dto) {
        Maintenance maintenance = modelMapper.map(dto, Maintenance.class);
        Maintenance saved = maintenanceRepository.save(maintenance);
        return modelMapper.map(saved, MaintenanceDto.class);
    }

    public String getMaintenanceOverdueAlert() {
        // Placeholder: Check overdue maintenance
        return "Maintenance overdue: Schedule now.";
    }

    // Routes
    public Object getAssignedRoute() {
        // Placeholder: Fetch assigned route
        return "Route data: Bus 15A";
    }

    // Fuel & Costs
    public FuelLogDto updateFuelLog(FuelLogDto dto) {
        FuelLog fuelLog = modelMapper.map(dto, FuelLog.class);
        FuelLog saved = fuelLogRepository.save(fuelLog);
        return modelMapper.map(saved, FuelLogDto.class);
    }

    public String getFuelLevelAlert() {
        // Placeholder: Check fuel level
        return "Fuel level low: 75% remaining.";
    }

    // Safety
    public void submitSafetyChecklist(SafetyChecklistDto dto) {
        SafetyChecklist checklist = modelMapper.map(dto, SafetyChecklist.class);
        safetyChecklistRepository.save(checklist);
    }

    // Reports
    public Object generateTripReport() {
        // Placeholder: Generate trip report
        return "Trip report: 8/8 completed";
    }

    // Announcements
    public List<AnnouncementDto> getAnnouncements() {
        List<Announcement> announcements = announcementRepository.findAll();
        return announcements.stream()
                .map(announcement -> modelMapper.map(announcement, AnnouncementDto.class))
                .collect(Collectors.toList());
    }

    // Attendance
    public void markAttendance(AttendanceDto dto) {
        Driver driver = driverRepository.findById(dto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("Driver not found"));
        Attendance attendance = modelMapper.map(dto, Attendance.class);
        attendanceRepository.save(attendance);
    }
}