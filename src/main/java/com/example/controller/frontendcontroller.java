package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.backendapi.user_service;
import com.example.entityall.user_db;

@Controller
public class frontendcontroller {
	
	@Autowired
	user_service serviceuser;
	
	@GetMapping("/")
	public String indexpage() {
		return "index";
	}
	
	@GetMapping("/loginpage")
	public String getpage() {
		return "loginpage";
	}
	
	@GetMapping("/register")
	public String registerpage() {
		return "registration";
	}
	
	@GetMapping("/register_data")
	public String registerform(@ModelAttribute user_db user) {
		serviceuser.add(user);
		 return "redirect:/loginpage";
	}
	
	
	
	
	
	
	

}
