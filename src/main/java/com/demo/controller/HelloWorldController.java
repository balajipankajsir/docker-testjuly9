package com.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;

public class HelloWorldController {

	@GetMapping("/message")
	public String getMessage(){
		return "Hello world boss";
	}
}
