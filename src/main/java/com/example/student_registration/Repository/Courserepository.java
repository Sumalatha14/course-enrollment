package com.example.student_registration.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.student_registration.Entity.Course;

public interface Courserepository  extends JpaRepository<Course, Long>{

}
