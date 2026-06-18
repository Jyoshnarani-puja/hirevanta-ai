package com.hirevanta_ai.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hirevanta_ai.dto.request.LoginRequest;
import com.hirevanta_ai.dto.request.RegisterRequest;
import com.hirevanta_ai.service.AuthService;
@RestController
@RequestMapping("/api/auth")
public class AuthController {
	@Autowired
	private AuthService authService;
	
	@PostMapping("/register")
	public String register(@RequestBody RegisterRequest request) {
		return authService.register(request);
	}
	@PostMapping("/login")
	public String login(@RequestBody LoginRequest request) {
	    return authService.login(request);
	}

}
