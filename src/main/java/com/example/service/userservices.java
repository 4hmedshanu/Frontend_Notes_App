package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.backendapi.user_service;
import com.example.entityall.user_db;


@Service
public class userservices implements UserDetailsService{
	
	@Autowired
	user_service user_api;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {		
		
		user_db u=user_api.findbyemail(username);
		
		if (u == null) {
			throw new UsernameNotFoundException("User not found with email: " + username);
		}
		
		return User.withUsername(u.getEmail()).password(u.getPassword()).roles(u.getRole()).build();
	}

}
