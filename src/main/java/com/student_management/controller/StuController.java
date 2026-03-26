package com.student_management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.student_management.entity.Student;
import com.student_management.service.StuService;

@RestController
@RequestMapping("/student")
public class StuController {
@Autowired
StuService service;
@PostMapping("/add")
public String addstudent(@RequestBody Student student) {
	service.addstudent(student);
	return "Added Successfully!!";}
	
	@DeleteMapping("/delete/{id}")
	public String deletestudent(@PathVariable Long id) {
		service.deletestudent(id);
		return "Student Deleted!!";}
	@GetMapping("/get")
	public List<Student> getstudent() {
		return service.getstudent();
	}
	@PutMapping("/update/{id}")
	public String updatestudent(
	        @PathVariable Long id,
	        @RequestBody Student student) throws Exception {

	    service.updatestudent(
	            id,
	            student.getStandard(),
	            student.getSection()
	    );

	    return "Updated Successfully!!!";
	}









}
