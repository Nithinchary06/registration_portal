package com.cvr.userdemo;

import java.util.*;

import org.springframework.stereotype.Service;

@Service
public class UserService{
	private UserRepository userRepository;

	public UserRepository getUserRepository() {
		return userRepository;
	}

	public void setUserRepository(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	public UserService(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}
	
	public User save(User user) {
		return userRepository.save(user);
	}
	
	
	public Optional<User> find(int id){
		return userRepository.findById(id);
	}
	
	public List<User> findAll(){
		return userRepository.findAll();
	}
	public User update(int id, User updatedUser) {
	    Optional<User> optionalUser = userRepository.findById(id);

	    if (optionalUser.isPresent()) {
	        User user = optionalUser.get();

	        user.setName(updatedUser.getName());
	        user.setEmail(updatedUser.getEmail());

	        return userRepository.save(user);
	    }

	    return null;
	}

	public String delete(int id) {
	    if (userRepository.existsById(id)) {
	        userRepository.deleteById(id);
	        return "User Deleted Successfully";
	    }

	    return "User Not Found";
	}
	
	public User patch(int id, User updatedUser) {

	    Optional<User> optionalUser = userRepository.findById(id);

	    if(optionalUser.isPresent()) {

	        User user = optionalUser.get();

	        if(updatedUser.getName() != null) {
	            user.setName(updatedUser.getName());
	        }

	        if(updatedUser.getEmail() != null) {
	            user.setEmail(updatedUser.getEmail());
	        }

	        return userRepository.save(user);
	    }

	    return null;
	}
	
}