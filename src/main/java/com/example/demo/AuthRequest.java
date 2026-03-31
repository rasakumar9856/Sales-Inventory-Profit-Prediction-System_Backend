package com.example.demo;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AuthRequest {
	
	
    private String username;
    private String password;
//    private String confirmPassword;
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	public AuthRequest(String username, String password, String confirmPassword) {
		super();
		this.username = username;
		this.password = password;

	}
	
    
    
    
}