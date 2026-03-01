package com.example.student_service.dto;



import java.util.List;

import com.example.student_service.bean.Student;



public class StudentResponse {

	    private Student student;
	    private List<Marks> marks;
		public Student getStudent() {
			return student;
		}
		public void setStudent(Student student) {
			this.student = student;
		}
		public List<Marks> getMarks() {
			return marks;
		}
		public void setMarks(List<Marks> marks) {
			this.marks = marks;
		}
		public StudentResponse(Student student, List<Marks> marks) {
			super();
			this.student = student;
			this.marks = marks;
		}
}
    
