package com.ecommerce.app.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.app.dto.UserRequestDto;
import com.ecommerce.app.dto.UserResponseDto;
import com.ecommerce.app.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
	private UserService userService;
	public UserController(UserService userService) {
		this.userService=userService;
	}
	
	@GetMapping("/name")
	public ResponseEntity<?> getUserName(@RequestBody UserRequestDto requestDto) {
		
		String name=userService.getUserName(requestDto);
		
		return ResponseEntity.status(200).body(name);
	
		
	}

}
