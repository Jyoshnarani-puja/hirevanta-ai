package com.hirevanta_ai.dto.request;

import com.hirevanta_ai.enums.Role;

import lombok.Data;

@Data
public class RegisterRequest {
	private String name;
	private String email;
	private String password;
	private Role role;

}
