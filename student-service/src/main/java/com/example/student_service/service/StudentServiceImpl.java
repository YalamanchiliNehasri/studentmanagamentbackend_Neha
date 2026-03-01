package com.example.student_service.service;

import java.util.List;

import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.example.student_service.api.MarksClient;
import com.example.student_service.bean.Student;

import com.example.student_service.dto.Marks;
import com.example.student_service.dto.StudentDTO;
import com.example.student_service.dto.StudentResponse;
import com.example.student_service.exception.ResourceNotFoundException;
import com.example.student_service.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository repository;

    @Autowired
    private MarksClient marksClient;
    
   
  //  private AttendanceClient attendanceClient;

    @Override
    public StudentDTO createStudent(StudentDTO dto) {

        Student student = new Student();
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setDepartment(dto.getDepartment());

        Student saved = repository.save(student);

        dto.setId(saved.getId());
        return dto;
    }

    @Override
    public StudentDTO getStudentById(Long id) {

        Student student = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found with id: " + id));

        StudentDTO dto = mapToDTO(student);

        List<Marks> marks = marksClient.getMarksByStudent(id);
        dto.setMarks(marks);

        return dto;
    }

    @Override
    public List<StudentDTO> getAllStudents() {

        return repository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteStudent(Long id) {

        marksClient.deleteMarksByStudentId(id);

        repository.deleteById(id);
    }

    @Override
    
    public StudentResponse getStudentWithMarks(Long id) {

        Student student = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found"));

        List<Marks> marks;

        try {
            marks = marksClient.getMarksByStudent(id);
        } catch (Exception e) {
            System.out.println("Marks Service not available");
            marks = new java.util.ArrayList<>();
        }
       // Attendance attendance = attendanceClient.getAttendance(id);
        return new StudentResponse(student, marks);
    }

    private StudentDTO mapToDTO(Student student) {

        StudentDTO dto = new StudentDTO();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        dto.setDepartment(student.getDepartment());

        return dto;
    }
    @Override
    public Student updateStudent(Long id, Student student) {

        Student existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        existing.setName(student.getName());
        existing.setEmail(student.getEmail());
        existing.setDepartment(student.getDepartment());

        return repository.save(existing);
    }
}