package com.ba.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user-management")
public class UserController {

	@GetMapping("/all")
	public String getAll() {
		return "Hi All";
	}
	
	@GetMapping("/user")
	public String getUser() {
		return "Hi User";
	}
	
	@GetMapping("/admin")
	public String getAdmin() {
		return "Hi Admin";
	}
}

//login security
/* 1. by adding security dependency we will see a login page automatically, username is user 
 * and password we can see in the console.
 * 2. configuring the username and password in the application yml 
 security:
    user:
      name: tom
      password: tom123
 * 3. to create multiple user with in memory
 */
