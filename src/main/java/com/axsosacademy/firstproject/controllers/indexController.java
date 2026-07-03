package com.axsosacademy.firstproject.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.axsosacademy.firstproject.models.User;
import com.axsosacademy.firstproject.services.UserService;

import jakarta.validation.Valid;

@Controller
public class indexController {

	private final UserService userService;
	
	public indexController(UserService userservice) {
		this.userService = userservice;
	}
	
	@RequestMapping("/")
	public String index() {
		return "index.jsp";
	}
	
	
	@RequestMapping("/login")
	public String login() {
		return "login.jsp";
	}
	
	@GetMapping("/registration")
	public String reg(@ModelAttribute("user") User user  ) {
		return "reg.jsp";
	}
	
	@PostMapping("/reg")
	public String registration(
			@Valid @ModelAttribute("user") User user, BindingResult result
			) {
			if ( result.hasErrors() ) {
				return "reg.jsp";
			}
			else {
				userService.createUser(user);
				return "redirect:/";
			}
		
		
	}

	
	//System.out.println("Our date is as below:");
	//System.out.println(Firstname+ " " + Lastname);
	//System.out.println(Password + " " + Email);
	
	// int vs Integer
	//String str = "20000";
	//int num = Integer.parseInt(str);

	//double x = 2.00;
	//Double.parseDouble("20.00");
}
