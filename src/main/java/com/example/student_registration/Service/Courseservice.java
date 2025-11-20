package com.example.student_registration.Service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.example.student_registration.Entity.Course;
import com.example.student_registration.Repository.Courserepository;

import lombok.RequiredArgsConstructor;



@Service
@RequiredArgsConstructor
public class Courseservice {
	 private final Courserepository courserepository;

	    public List<Course> getAllCourses() {
	        return courserepository.findAll();
	    }

	    public Course getCourse(Long id) {
	        return courserepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));
	    }


	    public Course createCourse(Course course) {
	        return courserepository.save(course);
	    }

	    public Course updateCourse(Long id, Course updated) {
	        Course course = getCourse(id);
	        course.setTitle(updated.getTitle());
	        course.setDescription(updated.getDescription());
	        course.setPrice(updated.getPrice());
	        return courserepository.save(course);
	    }

	    public void deleteCourse(Long id) {
	        courserepository.deleteById(id);
	    }
}
