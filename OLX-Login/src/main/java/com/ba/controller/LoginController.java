package com.ba.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ba.dto.LoginDto;
import com.ba.repo.BlackListedTokensRepo;
import com.ba.security.JwtUtils;
import com.ba.service.LoginService;

@RestController
@RequestMapping("/olx/login")
public class LoginController {
	@Autowired
	LoginService loginService;
	@Autowired
	AuthenticationManager authenticationManager;
	@Autowired
	JwtUtils jwtUtils;
	@Autowired
	UserDetailsService userDetailsService;
	@Autowired
	BlackListedTokensRepo blackListedTokenRepo;

	@PostMapping(value = "/user/authenticate")
	public ResponseEntity<String> userLogin(@RequestBody LoginDto loginDto) {
		String authenticate = loginService.authenticate(loginDto);
		return new ResponseEntity<String>(authenticate, HttpStatus.OK);
	}

	@DeleteMapping(value = "/user/logout")
	public ResponseEntity<Boolean> userLogout(@RequestHeader("Authorization") String auth) {
		Boolean logout = loginService.logout(auth);
		if (logout)
			return new ResponseEntity<Boolean>(logout, HttpStatus.OK);
		else
			return new ResponseEntity<Boolean>(logout, HttpStatus.BAD_REQUEST);
	}

	@PostMapping(value = "/user")
	public ResponseEntity<LoginDto> userRegister(@RequestBody LoginDto loginDto) {
		LoginDto loginDetail = loginService.register(loginDto);
		return new ResponseEntity<LoginDto>(loginDetail, HttpStatus.OK);
	}

	@GetMapping(value = "/user")
	public ResponseEntity<LoginDto> userDetails(@RequestHeader("Authorization") String auth) {
		LoginDto userDetail = loginService.userInformation(auth);
		return new ResponseEntity<LoginDto>(userDetail, HttpStatus.OK);
	}

	@GetMapping(value = "/user/token/validate")
	public ResponseEntity<Boolean> validatesToken(@RequestHeader("Authorization") String auth) {
		Boolean token = loginService.validateToken(auth);
		return new ResponseEntity<Boolean>(token, HttpStatus.OK);
	}

}
