package com.reborn.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.reborn.models.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {

}
