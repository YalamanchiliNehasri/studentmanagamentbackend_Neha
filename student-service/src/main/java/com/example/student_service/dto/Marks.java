package com.example.student_service.dto;

public class Marks {
	private Long id;
    private Long studentId;
   private int english;
   private int java;
   private int maths;
   public Long getId() {
	return id;
   }
   public void setId(Long id) {
	this.id = id;
   }
   public Long getStudentId() {
	return studentId;
   }
   public void setStudentId(Long studentId) {
	this.studentId = studentId;
   }
   public int getEnglish() {
	return english;
   }
   public void setEnglish(int english) {
	this.english = english;
   }
   public int getJava() {
	return java;
   }
   public void setJava(int java) {
     this.java = java;
   }
   public int getMaths() {
	return maths;
   }
   public void setMaths(int maths) {
	this.maths = maths;
   }
   public Marks(Long id, Long studentId, int english, int java, int maths) {
	super();
	this.id = id;
	this.studentId = studentId;
	this.english = english;
	this.java = java;
	this.maths = maths;
   }
 
   
  
}
