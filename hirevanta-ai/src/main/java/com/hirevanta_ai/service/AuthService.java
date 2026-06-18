package com.hirevanta_ai.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.hirevanta_ai.dto.request.LoginRequest;
import com.hirevanta_ai.dto.request.RegisterRequest;
import com.hirevanta_ai.entity.User;
import com.hirevanta_ai.repository.UserRepository;

@Service
public class AuthService {
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private PasswordEncoder passwordEncoder;
	public String register(RegisterRequest request) {
		if(userRepository.existsByEmail(request.getEmail())) {
			return "Email already exists";
		}
		User user = User.builder().name(request.getName()).email(request.getEmail())
				.password(passwordEncoder.encode(request.getPassword()))
				.role(request.getRole())
				.createdAt("2026-06-08")
				.build();
		
		userRepository.save(user);
		return "User Registered Successfully";
		
	}
	public String login(LoginRequest request) {

	    User user = userRepository.findByEmail(request.getEmail())
	            .orElse(null);

	    if (user == null) {
	        return "User not found";
	    }

	    if (!passwordEncoder.matches(
	            request.getPassword(),
	            user.getPassword())) {

	        return "Invalid Password";
	    }

	    return "Login Successful";
	}

}
