package com.example.marks_service.controller;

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

import com.example.marks_service.bean.Marks;
import com.example.marks_service.service.MarksService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/marks")
@RequiredArgsConstructor
@CrossOrigin("*")
public class MarksController {

	@Autowired
    private  MarksService service;

    @PostMapping
    public Marks add(@RequestBody Marks marks) {
        return service.addMarks(marks);
    }

    
    @GetMapping("/student/{studentId}")
    public List<Marks> getByStudentId(@PathVariable Long studentId) {
        return service.getMarks(studentId);
    }
    @DeleteMapping("/student/{studentId}")
    public void deleteMarksByStudent(@PathVariable Long studentId)
    {
    	service.deleteByStudentId(studentId);
    }
    
    @PutMapping("/{id}")
    public Marks updateMarks(@PathVariable Long id,
                             @RequestBody Marks marks) {

        return service.updateMarks(id, marks);
    }
}