package com.nimblix.Schoolprep.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nimblix.Schoolprep.dto.AssignmentDto;
import com.nimblix.Schoolprep.dto.AttendanceDto;
import com.nimblix.Schoolprep.dto.GradeDto;
import com.nimblix.Schoolprep.dto.McqTestDto;
import com.nimblix.Schoolprep.dto.StudentDto;
import com.nimblix.Schoolprep.entity.Assignment;
import com.nimblix.Schoolprep.entity.Attendance;
import com.nimblix.Schoolprep.entity.Grade;
import com.nimblix.Schoolprep.entity.McqTest;
import com.nimblix.Schoolprep.entity.Student;
import com.nimblix.Schoolprep.exception.ResourceNotFoundException;
import com.nimblix.Schoolprep.repository.AssignmentRepository;
import com.nimblix.Schoolprep.repository.AttendanceRepository;
import com.nimblix.Schoolprep.repository.GradeRepository;
import com.nimblix.Schoolprep.repository.McqTestRepository;
import com.nimblix.Schoolprep.repository.StudentRepository;

import java.util.List;

@Service
public class StaffService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private GradeRepository gradeRepository;

    @Autowired
    private AssignmentRepository assignmentRepository;

    @Autowired
    private McqTestRepository mcqTestRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private ModelMapper modelMapper;

    // Overview
    public Object getDashboardOverview() {
        // Placeholder: Fetch overview data (e.g., stats, summaries)
        return "Overview data"; // Replace with actual object
    }

    public Object refreshTodaySchedule() {
        // Placeholder: Update and return today's schedule
        return "Schedule data";
    }

    // Mark Attendance
    public AttendanceDto markAttendance(AttendanceDto dto) {
        if (dto.getStudentIds() == null || dto.getStudentIds().isEmpty()) {
            throw new RuntimeException("Missing students.");
        }
        Attendance attendance = modelMapper.map(dto, Attendance.class);
        Attendance saved = attendanceRepository.save(attendance);
        return modelMapper.map(saved, AttendanceDto.class);
    }

    // Grades
    public void submitGrades(List<GradeDto> dtos) {
        // Map and save grades
        dtos.forEach(dto -> {
            Grade grade = modelMapper.map(dto, Grade.class);
            gradeRepository.save(grade);
        });
    }

    public void updateGrades(List<GradeDto> dtos) {
        // Similar to submit, but update existing
        dtos.forEach(dto -> {
            Grade grade = gradeRepository.findById(dto.getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Grade not found"));
            modelMapper.map(dto, grade);
            gradeRepository.save(grade);
        });
    }

    public String getPendingReviewsAlert() {
        // Placeholder: Count pending assignments
        return "Pending reviews: 12 assignments to grade.";
    }

    // Assignments
    public AssignmentDto createAssignment(AssignmentDto dto) {
        Assignment assignment = modelMapper.map(dto, Assignment.class);
        Assignment saved = assignmentRepository.save(assignment);
        return modelMapper.map(saved, AssignmentDto.class);
    }

    public void gradeAssignment(AssignmentDto dto) {
        Assignment assignment = assignmentRepository.findById(dto.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Assignment not found"));
        // Update grades and feedback
        assignmentRepository.save(assignment);
    }

    // MCQ Tests
    public McqTestDto createMcqTest(McqTestDto dto) {
        McqTest test = modelMapper.map(dto, McqTest.class);
        McqTest saved = mcqTestRepository.save(test);
        return modelMapper.map(saved, McqTestDto.class);
    }

    public void publishTestResults(McqTestDto dto) {
        McqTest test = mcqTestRepository.findById(dto.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Test not found"));
        // Mark as published
        mcqTestRepository.save(test);
    }

    // My Students
    public void addStudentToClass(StudentDto dto) {
        Student student = studentRepository.findById(dto.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        // Update class assignment
        studentRepository.save(student);
    }

    public Object generateStudentReport(Long studentId) {
        // Placeholder: Generate report data
        return "Report data for student " + studentId;
    }

    // My Schedule
    public Object viewSchedule() {
        // Placeholder: Fetch schedule
        return "Schedule data: 3 completed, 3 upcoming.";
    }

    // Resources/Performance
    public void uploadResource(String resourceUrl) {
        // Placeholder: Save resource (e.g., to DB or storage)
    }

    public Object loadPerformanceAnalytics() {
        // Placeholder: Fetch analytics
        return "Performance data";
    }
}
