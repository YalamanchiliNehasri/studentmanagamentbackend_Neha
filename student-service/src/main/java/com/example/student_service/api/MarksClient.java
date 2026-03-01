

package com.example.student_service.api;

import java.util.List;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.student_service.dto.Marks;

@FeignClient(name = "marks-service")
public interface MarksClient {

    @GetMapping("/marks/student/{studentId}")
    List<Marks> getMarksByStudent(@PathVariable("studentId") Long studentId);
    
    @DeleteMapping("/marks/student/{studentId}")
    void deleteMarksByStudentId(@PathVariable Long studentId);
}