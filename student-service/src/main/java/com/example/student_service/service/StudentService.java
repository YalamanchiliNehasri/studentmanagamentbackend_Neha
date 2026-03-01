package com.example.student_service.service;

import java.util.List;

import com.example.student_service.bean.Student;
import com.example.student_service.dto.StudentDTO;
import com.example.student_service.dto.StudentResponse;

public interface StudentService {

    StudentDTO createStudent(StudentDTO dto);

    StudentDTO getStudentById(Long id);

    List<StudentDTO> getAllStudents();

    void deleteStudent(Long id);

    StudentResponse getStudentWithMarks(Long id);
    
    Student updateStudent(Long id, Student student);
}