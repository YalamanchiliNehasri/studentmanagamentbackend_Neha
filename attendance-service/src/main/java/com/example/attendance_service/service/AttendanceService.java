package com.example.attendance_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.attendance_service.bean.Attendance;
import com.example.attendance_service.repository.AttendanceRepository;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository repo;

    public Attendance save(Attendance a){
        return repo.save(a);
    }

    public Attendance getByStudent(Long studentId){
       Attendance attendance=repo.findByStudentId(studentId);
       if(attendance==null)
       {
    	   throw new RuntimeException("Attendance not found for student ");
       }
       return attendance;
    }
}
