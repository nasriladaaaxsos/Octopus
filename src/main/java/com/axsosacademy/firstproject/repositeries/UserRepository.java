package com.axsosacademy.firstproject.repositeries;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.axsosacademy.firstproject.models.User;

@Repository
public interface UserRepository extends CrudRepository<User, Long>{

	
}
