package com.student_management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student_management.entity.Student;
import com.student_management.repo.StuRepo;
@Service
public class StuService {
	
	
	@Autowired
	StuRepo repo;

	public void addstudent(Student student) {
		repo.save(student);
		
	}

	public void deletestudent(Long id) {
		repo.deleteById(id);
		
	}

	public List<Student> getstudent() {
		
		return repo.findAll();
	}

	public void updatestudent(Long id,Integer standard, Character section) throws Exception {

	    Student student = repo.findById(id).orElseThrow(() -> new Exception("Student not found!!"));

	    student.setStandard(standard);
	    student.setSection(section);

	    repo.save(student);
	}


}
