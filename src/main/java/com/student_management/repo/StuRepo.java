package com.student_management.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.student_management.entity.Student;

@Repository
public interface StuRepo extends JpaRepository<Student,Long> {

}
