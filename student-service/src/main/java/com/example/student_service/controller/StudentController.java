package com.example.student_service.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.student_service.bean.Student;
import com.example.student_service.dto.StudentDTO;
import com.example.student_service.dto.StudentResponse;
import com.example.student_service.service.StudentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
@CrossOrigin("*")
public class StudentController {

	@Autowired
    private  StudentService service;

    @PostMapping
    public StudentDTO create(@RequestBody StudentDTO dto) {
        return service.createStudent(dto);
    }

    @GetMapping("/{id}")
    public StudentDTO getById(@PathVariable Long id) {
        return service.getStudentById(id);
    }

    @GetMapping
    public List<StudentDTO> getAll() {
        return service.getAllStudents();
    }
    @GetMapping("marks/{id}")
    public StudentResponse getStudent(@PathVariable Long id) {
        return service.getStudentWithMarks(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteStudent(id);
        return "Student deleted successfully";
    }
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id,
                                 @RequestBody Student student) {

        return service.updateStudent(id, student);
    }
}