package com.tcs.ems.contoller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.ems.dto.RegisterRequest;
import com.tcs.ems.service.UserService;

@RestController
@RequestMapping("/users")
public class UserContoller {
	
	private UserService userService;

	public UserContoller(UserService userService) {
		this.userService = userService;
	}
	
	@PostMapping("/register")
	private String register( @RequestBody RegisterRequest registerRequest) {
		return userService.register(registerRequest);
		
	}
	
	

}
