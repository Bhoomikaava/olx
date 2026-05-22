package com.ba.security;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ba.entity.LoginEntity;
import com.ba.repo.LoginRepo;

@Service
public class UserDeatilsServiceImpl implements UserDetailsService{
	 @Autowired
	 private LoginRepo loginRepo;

	  @Autowired
	  private PasswordEncoder passwordEncoder;

	  @Override
	    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	        // Load the username from database using repository API
	        List<LoginEntity> userEntityList = loginRepo.findByUsername(username);

	        if (userEntityList == null || userEntityList.size() == 0) {
	            throw new UsernameNotFoundException("User not found with username: " + username);
	        } else {
	        	LoginEntity userE = userEntityList.get(0);
	            
	            Collection<SimpleGrantedAuthority> authorities = new ArrayList<>();
	            String userRoles = userE.getRoles();
	            
	            for (String role : userRoles.split(",")) {
	                SimpleGrantedAuthority authority = new SimpleGrantedAuthority(role);
	                authorities.add(authority);
	            }

	            User user = new User(
	                userE.getUsername(), 
	                passwordEncoder.encode(userE.getPassword()), 
	                authorities
	            );
	            
	            return user;
	        }
	    }
}
