package com.student_management.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	private String name;
	private Integer standard;
	private Character section;
	public Student() {
		super();
	}
	public Student(Long id, String name, Integer standard, Character section) {
		super();
		this.id = id;
		this.name = name;
		this.standard = standard;
		this.section = section;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Integer getStandard() {
		return standard;
	}
	public void setStandard(Integer standard) {
		this.standard = standard;
	}
	public Character getSection() {
		return section;
	}
	public void setSection(Character section) {
		this.section = section;
	}
	

}
