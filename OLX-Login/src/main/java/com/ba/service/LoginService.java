package com.ba.service;

import com.ba.dto.LoginDto;

public interface LoginService {
	public String authenticate(LoginDto loginDto);

	public Boolean logout(String authToken);

	public LoginDto register(LoginDto loginDto);

	public LoginDto userInformation(String authtoken);

	public boolean validateToken(String authtoken);
}
