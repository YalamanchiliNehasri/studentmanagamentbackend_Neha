package com.example.marks_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.marks_service.bean.Marks;


public interface MarksService {

    Marks addMarks(Marks marks);

    List<Marks> getMarks(Long studentId);
    void deleteByStudentId(Long studentId);
    
    Marks updateMarks(Long id, Marks marks);
}