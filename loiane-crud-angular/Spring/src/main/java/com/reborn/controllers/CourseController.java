package com.reborn.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.reborn.models.Course;
import com.reborn.repositories.CourseRepository;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/api/courses")
public class CourseController {
	
	private final CourseRepository courseRepo;
	
	@GetMapping
	public List<Course> findAllCourses() {
		return courseRepo.findAll();
	}
}
