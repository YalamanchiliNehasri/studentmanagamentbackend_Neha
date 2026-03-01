package com.example.attendance_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.attendance_service.bean.Attendance;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    Attendance findByStudentId(Long studentId);
}
