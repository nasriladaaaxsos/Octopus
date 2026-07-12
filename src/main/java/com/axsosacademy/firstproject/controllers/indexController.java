package com.axsosacademy.firstproject.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.BindParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.axsosacademy.firstproject.models.Team;
import com.axsosacademy.firstproject.models.User;
import com.axsosacademy.firstproject.models.loginUser;
import com.axsosacademy.firstproject.services.TeamService;
import com.axsosacademy.firstproject.services.UserService;

import jakarta.validation.Valid;

@Controller
public class indexController {

	private final UserService userService;
	private final TeamService teamService;
	
	public indexController(UserService userservice,TeamService teamService) {
		this.userService = userservice;
		this.teamService=teamService;
	}
	
	@RequestMapping("/")
	public String index(Model model,@ModelAttribute("userLogin") loginUser login, @ModelAttribute("users") User user) {
		
		model.addAttribute("userLogin",new loginUser());
		model.addAttribute("user",new User());
		return "home.jsp";
	}
	

	@PostMapping("/login")
	public String loginUser(@Valid @ModelAttribute("userLogin") loginUser login,BindingResult result, Model model){
		if(result.hasErrors()) { // basic 
			model.addAttribute("users",new User());
			return "home.jsp";
		}
		userService.login(login  , result);
		
		if (result.hasErrors()) {
			model.addAttribute("users",new User());
			return "home.jsp";
		}
		
		return "redirect:/";
		
	}
		
	@PostMapping("/registration")
	public String createUser(@Valid @ModelAttribute("users") User user,BindingResult result, Model model){
		System.out.println("I am here");
		if(result.hasErrors()) {
			model.addAttribute("userLogin",new loginUser());
			//System.out.println("Erros inside the binding result");
			return "home.jsp";
		}
		
		//System.out.println("create users if statment");
		userService.register(user, result);
			
		if (result.hasErrors()) {
			model.addAttribute("userLogin", new loginUser());
			return "home.jsp";
		}
		
		return "redirect:/";
		
	}
		
	@RequestMapping("/createTeam")
	public String createTeam(@ModelAttribute("team") Team team) {
		
		return "createTeam.jsp";
	}
	
	@PostMapping("/creatingTeam")
	public String creatingTeam(@Valid @ModelAttribute Team team,  BindingResult result) {
		if(result.hasErrors()) {
			return "createTeam.jsp";
		}
		else {
			teamService.createTeam(team);
			return "redirect:/";
		}
	}
	
//	@RequestMapping("/login")
//	public String login() {
//		return "login.jsp";
//	}
//	
//	@GetMapping("/registration")
//	public String reg(@ModelAttribute("user") User user  ) {
//		return "reg.jsp";
//	}
	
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
	
	@RequestMapping("/show/team")
	public String goToShow(Model model) {
		model.addAttribute("teams",teamService.showAll());
		return "show.jsp";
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
