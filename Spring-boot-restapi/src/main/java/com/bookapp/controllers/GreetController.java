package com.bookapp.controllers;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetController {

	
	// methods are restapis
	
	// http://localhost:8080/greet
	@GetMapping("/greet")
	public String greet() {
		return "Have a great day";
	}
	// http://localhost:8080/show-books
	@GetMapping("/show-books")
	public List<String> getAll(){
		return Arrays.asList("Java","Spring","css");
	}	

	// http://localhost:8080/welcome/uname/priya
	@GetMapping("/welcome/uname/{username}")  //{} is placeholder
	public String welcomeUser(@PathVariable String username) {
		return "welcome "+username;
	}
	
	
	
	// http://localhost:8080/print-data?courseName=Java
	@GetMapping("/print-data")
	public String printData(@RequestParam("courseName")  String course) {
		return "Selected Course: "+course;
	}



}