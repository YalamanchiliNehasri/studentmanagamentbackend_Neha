//package com.example.student_service.api;
//
//import org.springframework.cloud.openfeign.FeignClient;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//
//import com.example.student_service.dto.Attendance;
//
//@FeignClient(name = "attendance-service")
//public interface AttendanceClient {
//
//    @GetMapping("/attendance/student/{studentId}")
//    Attendance getAttendance(@PathVariable Long studentId);
//}
