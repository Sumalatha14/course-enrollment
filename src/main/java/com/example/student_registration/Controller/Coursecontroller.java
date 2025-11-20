package com.example.student_registration.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.student_registration.Entity.Course;
import com.example.student_registration.Service.Courseservice;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class Coursecontroller {
	 private final Courseservice courseservice;

	    @GetMapping
	    public List<Course> getCourses() {
	        return courseservice.getAllCourses();
	    }

	    @GetMapping("/{id}")
	    public Course getCourse(@PathVariable Long id) {
	        return courseservice.getCourse(id);
	    }

	    @PostMapping
	    public Course createCourse(@RequestBody Course course) {
	        return courseservice.createCourse(course);
	    }

	    @PutMapping("/{id}")
	    public Course updateCourse(@PathVariable Long id, @RequestBody Course course) {
	        return courseservice.updateCourse(id, course);
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
	        courseservice.deleteCourse(id);
	        return ResponseEntity.noContent().build();
	    }

}
