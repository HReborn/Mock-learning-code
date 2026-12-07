package com.reborn;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.reborn.models.Course;
import com.reborn.repositories.CourseRepository;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}
	
	@Bean
	CommandLineRunner initDatabaseWithTestData(CourseRepository courseRepo) {
		Course angular = new Course();
		Course spring = new Course();
		Course javing = new Course();
		angular.setName("Angular");
		spring.setName("Spring");
		javing.setName("Javing");
		angular.setCategory("front-end");
		spring.setCategory("back-end");
		javing.setCategory("programming-language");
		List<Course> courses = List.of(angular,spring,javing);
		return args -> {
			courseRepo.deleteAll();
			courseRepo.saveAll(courses);
		};
	};
}