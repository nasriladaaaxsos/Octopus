package com.axsosacademy.firstproject.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.axsosacademy.firstproject.services.UserService;

@Controller
public class indexController {

	private final UserService userService;
	
	public indexController(UserService userservice) {
		this.userService = userservice;
	}
	
	@RequestMapping("/")
	public String index() {
		String firstname = "Chaker";
		String Lastname = "Ibrahim";
		String email = "chaker.ibhraim2026brazil@gmail.com";
		String password = "1111111111111111111111111111111";
		userService.createUser(firstname, Lastname, email, password);
		return "index.jsp";
	}
	
	
	@RequestMapping("/login")
	public String login() {
		return "login.jsp";
	}

}
