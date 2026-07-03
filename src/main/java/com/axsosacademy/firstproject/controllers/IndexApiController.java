package com.axsosacademy.firstproject.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.PostConstruct;

@RestController
public class IndexApiController {

	public IndexApiController() {
		// TODO Auto-generated constructor stub
	}
	
	@PostMapping("/mobileReg")
	public String regFromMobile(
			@RequestParam(name = "firstname") String Firstname,
			@RequestParam(name = "lastname") String Lastname,
			@RequestParam(name = "password") String Password,
			@RequestParam( name = "email") String Email
			) {
		
		return Firstname+ " - " + Lastname + " - " + Password +" - " + Email;
	}
	
	//int vs Integer

}
