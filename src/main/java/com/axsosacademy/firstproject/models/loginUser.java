package com.axsosacademy.firstproject.models;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class loginUser {
	

	@NotNull(message ="Email is required")
	@Email(message = "Invalid email format.")
	@Size(min = 10, max = 200, message = "The Email should be between 10 and 200 chars")
	private String email;
	
	@NotNull(message ="Password is required")
	@Size(min = 10,max =200,message = "Password must be at least 10 chars")
	private String password;

	public loginUser() {
		// TODO Auto-generated constructor stub
	}
	public loginUser( String email, String password) {
		this.email = email;
		this.password = password;
	}
	
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}

}
