package com.example.backendapi;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.entityall.note;
import com.example.entityall.user_db;

@FeignClient(name = "notes-backend", url = "https://backend-api-notes-apps.onrender.com")

public interface user_service {
	
	@GetMapping("/user")
	List<user_db> getuser();
	
	@PostMapping("/user")
	user_db add(@RequestBody user_db user);
	
	@GetMapping("/user/byemail/{email}")
	user_db findbyemail(@PathVariable("email") String email);
	
	@GetMapping("/user/getsingle/{id}")
	 user_db getsingleuser(@PathVariable int id);
	
	
	
	// note backend 
	
	@GetMapping("/note/byuserid/{id}")
	List<note> byuserid(@PathVariable int id);
	
	@GetMapping("/note/getnote/{id}")
	note getsinglenode(@PathVariable int id );
	
	
	@PostMapping("/note")
	note createnote(@RequestBody note note);
	
	@DeleteMapping("/note/deletesingle/{id}")
	boolean deletesingle(@PathVariable int id);
	
   @PutMapping("/note/update/{id}")
   note updatesingle(@PathVariable int id,@RequestBody note note);
	
	
	
	
}
