package com.axsosacademy.firstproject.services;

import java.util.List;
import java.util.Optional;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.boot.context.properties.bind.BindResult;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

import com.axsosacademy.firstproject.models.User;
import com.axsosacademy.firstproject.models.loginUser;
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

	public void createUser(User user) {
		userRepo.save( user   );
		
	}
	
	
	
	public List<User> getAllUsers(){
		return (List<User>) userRepo.findAll();
		
	}
	
	
	public User register(User newUser, BindingResult result) {
		//Check if the provided email in newUser object is taken or not
		Optional<User> regUser = userRepo.findByEmail(newUser.getEmail());
		if ( regUser.isPresent()) {
			//System.out.println("User email is alreadyl taken Abdallah");
			result.rejectValue("email", "Email.Exsists", "This Email already exists!" );
		}
		
		// Check if password is not matching confirm password.
		if ( !newUser.getPassword().equals(newUser.getConfirm())  ) {
			result.rejectValue("password", "Not.Match", "Passwords not match!" );
		}
		
		 // Return null if result has errors
		if (result.hasErrors()) {
			return null;
		}
		
		String hash = BCrypt.hashpw(   newUser.getPassword()   , BCrypt.gensalt()      );
		newUser.setPassword(hash);
		return userRepo.save( newUser );  // it will save user and retrun object from created new user.
		
	}
	
	public User login(loginUser loginUser, BindingResult result) {
		Optional<User> loginUser_ = userRepo.findByEmail(loginUser.getEmail());
		if ( loginUser_.isEmpty()) {
			result.rejectValue("email","Not Found" , "Email does not exist" );
			return null;
		}
		
		User user = loginUser_.get();
		
		 // Reject if BCrypt password match fails
		if (!BCrypt.checkpw(loginUser.getPassword(), user.getPassword())) {
			result.rejectValue("password", "invalid" , "Email or Password does not exist");
			return null;
		}
		
		
    	return user;
    	
		
	}
	
	
}
