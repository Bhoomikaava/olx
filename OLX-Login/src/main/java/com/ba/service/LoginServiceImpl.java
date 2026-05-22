package com.ba.service;

import java.time.ZoneId;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.ba.dto.LoginDto;
import com.ba.entity.LoginEntity;
import com.ba.entity.UserDocument;
import com.ba.exception.LoginFailedException;
import com.ba.repo.BlackListedTokensRepo;
import com.ba.repo.LoginRepo;
import com.ba.security.JwtUtils;

@Service
public class LoginServiceImpl implements LoginService {
	@Autowired
	LoginRepo loginRepo;
	@Autowired
	ModelMapper modelMapper;
	@Autowired
	AuthenticationManager authenticationManager;
	@Autowired
	JwtUtils jwtUtils;
	@Autowired
	UserDetailsService userDetailsService;
	@Autowired
	BlackListedTokensRepo blackListedTokensRepo;

	@Override
	public String authenticate(LoginDto loginDto) {
		// TODO Auto-generated method stub
		try {
			String jwtToken = jwtUtils.generateToken(loginDto.getUsername());
			authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(loginDto.getUsername(), loginDto.getPassword()));
			return jwtToken;

		} catch (AuthenticationException e) {
			throw new LoginFailedException();
		}
	}

	@Override
	public Boolean logout(String authToken) {
		// TODO Auto-generated method stub
		try {
			if (validateToken(authToken)) {

				return true;
			} else {

				UserDocument blackListedTokensEntity = new UserDocument();
				String jwtToken = authToken.substring(7);
				blackListedTokensEntity.setToken(jwtToken);
				blackListedTokensEntity.setUsername(jwtUtils.extractUsername(jwtToken));
				blackListedTokensEntity.setNatural_expiry_date(jwtUtils.extractExpiration(jwtToken).toInstant()
						.atZone(ZoneId.systemDefault()).toLocalDateTime());
				blackListedTokensRepo.save(blackListedTokensEntity);
				throw new Exception();
			}

		} catch (Exception e) {
			return false;
		}
	}

	@Override
	public LoginDto register(LoginDto loginDto) {
		// TODO Auto-generated method stub
		LoginEntity userEntity = modelMapper.map(loginDto, LoginEntity.class);
		userEntity = loginRepo.save(userEntity);
		loginDto = modelMapper.map(userEntity, LoginDto.class);
		return loginDto;
	}

	@Override
	public LoginDto userInformation(String authtoken) {
		// TODO Auto-generated method stub
		String jwtToken = authtoken.substring(7);
		String username = jwtUtils.extractUsername(jwtToken);
		List<LoginEntity> userEntityList = loginRepo.findByUsername(username);
		LoginEntity userEntity = userEntityList.get(0);
		LoginDto userDto = modelMapper.map(userEntity, LoginDto.class);
		return userDto;
	}

	@Override
	public boolean validateToken(String authtoken) {
		// TODO Auto-generated method stub
		try {
			String jwtToken = authtoken.substring(7);
			// "Bearer "before giving authorization in swagger,here it will remove
			String username = jwtUtils.extractUsername(jwtToken);
			UserDetails userDetails = userDetailsService.loadUserByUsername(username);
			boolean result = jwtUtils.validateToken(jwtToken, userDetails);
			return result;
		} catch (Exception e) {
			return false;
		}
	}

}
