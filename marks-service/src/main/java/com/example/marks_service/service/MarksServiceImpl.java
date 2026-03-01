package com.example.marks_service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.marks_service.bean.Marks;
import com.example.marks_service.repository.MarksRepository;

@Service
public class MarksServiceImpl implements MarksService {

	@Autowired
    private  MarksRepository repository;
	
	
    @Override
    public Marks addMarks(Marks marks) {
        return repository.save(marks);
    }

    @Override
    public List<Marks> getMarks(Long studentId) {
    	List<Marks> marks=repository.findByStudentId(studentId);
    	    
        return marks;
    }
    @Override
    public void deleteByStudentId(Long studentId)
    {
    	repository.deleteByStudentId(studentId);
    }
    
    @Override
    public Marks updateMarks(Long id, Marks marks) {

        Marks existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Marks not found"));

        existing.setEnglish(marks.getEnglish());
        existing.setJava(marks.getJava());
        existing.setMaths(marks.getMaths());

        return repository.save(existing);
    }
}