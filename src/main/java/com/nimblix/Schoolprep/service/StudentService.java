package com.nimblix.Schoolprep.service;

import org.modelmapper.ModelMapper; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.nimblix.Schoolprep.dto.AnnouncementDto;
import com.nimblix.Schoolprep.dto.ExamDto;
import com.nimblix.Schoolprep.dto.StudentDto;
import com.nimblix.Schoolprep.entity.Announcement;
import com.nimblix.Schoolprep.entity.Assignment;
import com.nimblix.Schoolprep.entity.Exam;
import com.nimblix.Schoolprep.entity.Student;
import com.nimblix.Schoolprep.exception.ResourceNotFoundException;
import com.nimblix.Schoolprep.repository.AnnouncementRepository;
import com.nimblix.Schoolprep.repository.AssignmentRepository;
import com.nimblix.Schoolprep.repository.ExamRepository;
import com.nimblix.Schoolprep.repository.StudentRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private AssignmentRepository assignmentRepository;

    @Autowired
    private ExamRepository examRepository;

    @Autowired
    private AnnouncementRepository announcementRepository;

    @Autowired
    private ModelMapper modelMapper;

    // Quick Actions
    public Object getTodaySchedule() {
        // Placeholder: Fetch student's schedule for today
        return "Schedule data: 3 classes"; // Replace with actual schedule data
    }

    public String getBusTrackingEta() {
        // Placeholder: Fetch bus ETA (e.g., from GPS service)
        return "15 minutes"; // Replace with real ETA
    }

    public void submitAssignment(Long assignmentId, MultipartFile file) {
        // Validate file size (e.g., max 5MB)
        if (file.getSize() > 5 * 1024 * 1024) {
            throw new RuntimeException("File too large.");
        }
        Assignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Assignment not found"));
        // Save file (e.g., to S3 or local storage) and update assignment status
        // Placeholder: Assume submission logic
    }

    // Classes
    public Object getClassDetails(Long classId) {
        // Placeholder: Fetch class details
        return "Class data: Mathematics with Mrs. Sharma";
    }

    public String getHomeworkReminders() {
        // Placeholder: Query pending assignments
        return "Homework reminder: 2 pending assignments.";
    }

    // Exams
    public List<ExamDto> getExamSchedule() {
        // Fetch exams for student
        List<Exam> exams = examRepository.findAll(); // Filter by student if needed
        return exams.stream()
                .map(exam -> modelMapper.map(exam, ExamDto.class))
                .collect(Collectors.toList());
    }

    public Object getExamResults() {
        // Placeholder: Fetch exam results
        return "Exam results data";
    }

    // Transportation
    public Object getRouteUpdate() {
        // Placeholder: Fetch route data
        return "Route data: Bus 15A";
    }

    public String getBusDelayAlert() {
        // Placeholder: Check for delays
        return "Bus delayed: Check for updates.";
    }

    // Announcements
    public List<AnnouncementDto> getAnnouncements() {
        List<Announcement> announcements = announcementRepository.findAll();
        return announcements.stream()
                .map(announcement -> modelMapper.map(announcement, AnnouncementDto.class))
                .collect(Collectors.toList());
    }

    // Profile/Actions
    public StudentDto updateProfile(StudentDto dto) {
        Student student = studentRepository.findById(dto.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        modelMapper.map(dto, student);
        Student updated = studentRepository.save(student);
        return modelMapper.map(updated, StudentDto.class);
    }
}
