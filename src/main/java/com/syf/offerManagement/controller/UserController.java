package com.syf.offerManagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.syf.offerManagement.model.UserDto;
import com.syf.offerManagement.model.UserResponse;
import com.syf.offerManagement.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	UserService userService;
	
	@PostMapping("/signup")
	public UserResponse register(@RequestBody UserDto userDto) {
		
		return userService.registerUser(userDto);
		
	}
	@PostMapping("/login")
	public UserResponse login(@RequestBody UserDto userDto) {

		return userService.verify(userDto);
		
	}
	
	

}
