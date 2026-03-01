package com.example.attendance_service.bean;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name="attendance")
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long studentId;

    private Integer totalClasses;
    private Integer attendedClasses;

    private Double percentage;

    @PrePersist
    @PreUpdate
    public void calculatePercentage() {
        if (totalClasses != null && totalClasses > 0) {
            percentage =
                (attendedClasses * 100.0) / totalClasses;
        }
        else {
        	percentage=0.0;
        }
    }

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

	public Integer getTotalClasses() {
		return totalClasses;
	}

	public void setTotalClasses(Integer totalClasses) {
		this.totalClasses = totalClasses;
	}

	public Integer getAttendedClasses() {
		return attendedClasses;
	}

	public void setAttendedClasses(Integer attendedClasses) {
		this.attendedClasses = attendedClasses;
	}

	public Double getPercentage() {
		return percentage;
	}

	public void setPercentage(Double percentage) {
		this.percentage = percentage;
	}

	public Attendance(Long id, Long studentId, Integer totalClasses, Integer attendedClasses, Double percentage) {
		super();
		this.id = id;
		this.studentId = studentId;
		this.totalClasses = totalClasses;
		this.attendedClasses = attendedClasses;
		this.percentage = percentage;
	}

    // getters setters
}
