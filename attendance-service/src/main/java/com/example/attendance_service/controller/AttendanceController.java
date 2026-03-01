package com.example.attendance_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.attendance_service.bean.Attendance;
import com.example.attendance_service.service.AttendanceService;

@RestController
@RequestMapping("/attendance")
@CrossOrigin("*")
public class AttendanceController {

    @Autowired
    private AttendanceService service;

    @PostMapping
    public Attendance save(@RequestBody Attendance a){
        return service.save(a);
    }

    @GetMapping("/student/{studentId}")
    public Attendance get(@PathVariable Long studentId){
        return service.getByStudent(studentId);
    }
}
