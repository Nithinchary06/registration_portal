package com.cvr.userdemo;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/users")
public class UserController {
	
	private UserService userService;
	public UserController(UserService userService) {
		this.userService=userService;
	}
	
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public User save(@RequestBody User user) {
		return userService.save(user);
	}
	
	@GetMapping("/{id}")
	public Optional<User> find(@PathVariable int id){
		return userService.find(id);
	}
	
	@GetMapping
	public List<User> findAll(){
		return userService.findAll();
	}
	
	@PutMapping("/{id}")
	public User update(@PathVariable int id,
	                   @RequestBody User user) {
	    return userService.update(id, user);
	}
	
	@DeleteMapping("/{id}")
	public String delete(@PathVariable int id) {
	    return userService.delete(id);
	}
	
	@PatchMapping("/{id}")
	public User patch(@PathVariable int id,
	                  @RequestBody User user) {
	    return userService.patch(id, user);
	}
}
