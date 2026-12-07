package com.reborn.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class HelloWorldController {
	
	@GetMapping
	public String sayHello() {
		return "Hello world! Spring is ready to roll!!";
	}
}
