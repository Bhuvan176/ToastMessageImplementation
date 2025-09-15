package com.nimblix.Schoolprep.service;

import com.nimblix.Schoolprep.dto.*;
import com.nimblix.Schoolprep.entity.*;
import com.nimblix.Schoolprep.exception.ResourceNotFoundException;
import com.nimblix.Schoolprep.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private FinanceRepository financeRepository;

    @Autowired
    private MaintenanceRepository maintenanceRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private DriverRepository driverRepository;

    @Autowired
    private ModelMapper modelMapper;

    // ---------------- Students ----------------
    public StudentDto addStudent(StudentDto dto) {
        if (studentRepository.findByRollNumber(dto.getRollNumber()).isPresent()) {
            throw new RuntimeException("Duplicate roll number.");
        }
        Student student = modelMapper.map(dto, Student.class);
        Student saved = studentRepository.save(student);
        return modelMapper.map(saved, StudentDto.class);
    }

    public StudentDto updateStudent(Long id, StudentDto dto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + id));
        modelMapper.map(dto, student);
        Student updated = studentRepository.save(student);
        return modelMapper.map(updated, StudentDto.class);
    }

    // ---------------- Attendance ----------------
    public AttendanceDto submitAttendance(AttendanceDto dto) {
        Attendance attendance = modelMapper.map(dto, Attendance.class);
        Attendance saved = attendanceRepository.save(attendance);
        return modelMapper.map(saved, AttendanceDto.class);
    }

    public String getLowAttendanceAlert() {
        // TODO: Replace with real DB logic
        return "Low attendance alert: Class 7-B below threshold.";
    }

//    public void markTeacherAttendance(AttendanceDto dto) {
//        Teacher teacher = teacherRepository.findById(dto.getUserId())
//                .orElseThrow(() -> new ResourceNotFoundException("Teacher not found with id " + dto.getUserId()));
//        // TODO: Save teacher attendance in DB
//    }
    public void markTeacherAttendance(AttendanceDto dto) {
        Teacher teacher = teacherRepository.findById(dto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("Teacher not found with id " + dto.getUserId()));

        Attendance attendance = new Attendance();
        attendance.setUserId(teacher.getId()); // Linking to teacher
        attendance.setDate(dto.getDate());
        attendance.setPresent(dto.isPresent());

        attendanceRepository.save(attendance);
    }


    // ---------------- Analytics ----------------
    public Object getAnalytics() {
        // TODO: Replace with actual analytics
        return null;
    }

    // ---------------- Finances ----------------
    public FinanceDto recordPayment(FinanceDto dto) {
        Finance finance = modelMapper.map(dto, Finance.class);
        Finance saved = financeRepository.save(finance);
        return modelMapper.map(saved, FinanceDto.class);
    }

    public String getPendingFeesAlert() {
        // TODO: Replace with real overdue check
        return "Pending fees alert: 23 families overdue.";
    }

    // ---------------- Maintenance ----------------
    public MaintenanceDto scheduleMaintenance(MaintenanceDto dto) {
        Maintenance maintenance = modelMapper.map(dto, Maintenance.class);
        Maintenance saved = maintenanceRepository.save(maintenance);
        return modelMapper.map(saved, MaintenanceDto.class);
    }

    public String getHighPriorityMaintenanceAlert() {
        // TODO: Replace with actual check
        return "High priority maintenance due tomorrow.";
    }

    // ---------------- Drivers ----------------
//    public void updateDriverStatus(Long id, String status) {
//        Driver driver = driverRepository.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Driver not found with id " + id));
//        driver.setStatus(status);
//        driverRepository.save(driver);
//    }
    public void updateDriverStatus(Long id, String status) {
        Driver driver = driverRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Driver not found with id " + id));

        driver.setStatus(status);  // Example: "available", "on-duty", etc.
        driverRepository.save(driver);
    }

}
