package com.axsosacademy.firstproject.services;

import org.springframework.stereotype.Service;

import com.axsosacademy.firstproject.models.User;
import com.axsosacademy.firstproject.repositeries.UserRepository;

@Service
public class UserService {

	private final UserRepository userRepo;
	
	public UserService(UserRepository userRepo) {
		this.userRepo = userRepo;
	}
	
	public void test() {
		
	}
	
	public boolean login(String username, String password) {
		
		return true;
	}

	public void createUser(String firstname, String lastname, String email, String password) {
		User user = new User(firstname,lastname,email,password);
		userRepo.save( user   );
		
	}
}
