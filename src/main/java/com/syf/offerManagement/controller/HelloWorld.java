package com.syf.offerManagement.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class HelloWorld {
	@GetMapping("hello")
	@PreAuthorize("hasRole('ADMIN')")
	public String helloWorld() {
		return "hello world!";
	}

}
