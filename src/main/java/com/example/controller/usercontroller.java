package com.example.controller;


import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.backendapi.user_service;
import com.example.entityall.note;
import com.example.entityall.user_db;


@Controller
@RequestMapping("/user")
public class usercontroller {
	
	@Autowired
	user_service user_service;
	static int  id=0;
	
	
	public int getCurrentUserId(Principal principal) {
	    String email = principal.getName();
	    user_db u = user_service.findbyemail(email);
	    return u.getId();
	}
	
	

	

	
	@PreAuthorize("hasRole('User')")
	@GetMapping("/note")
	public String notepage(Principal princi, Model mo ) {
		
		try {
			int idd=getCurrentUserId(princi);
			List<note> notedata=user_service.byuserid(idd);
			mo.addAttribute("notedata",notedata);
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}
		
		
	    return "notepage";
	}
	
	
	@GetMapping("/addnewnotes")
	public String addnewnotes(Principal prin) {
		int idd=getCurrentUserId(prin);
		return "Addnotesform";
	}
	
	@GetMapping("/addnotesdata")
	
	public String addnotesdataform(@ModelAttribute note note, Principal prin ) {
		int userid=getCurrentUserId(prin);
		note.setPublic(true);
		user_db u=user_service.getsingleuser(userid);
		note.setUser(u);
		user_service.createnote(note);
		  return "redirect:/user/note";
	}
	
	@GetMapping("/notedelete/{id}")
	public String notedeletebyid(@PathVariable("id") int id) {
		boolean flag =user_service.deletesingle(id);
		if(flag==true) {
			return "redirect:/user/note";
		}
		return "done";
	}
	
	@GetMapping("/noteupdate/{id}")	
	public String noteupdatebyid(@PathVariable("id") int id, Model mo) {
		note no=user_service.getsinglenode(id);
		mo.addAttribute("no",no);
		return "updatenotesform";
	}
	
	@GetMapping("/updatenotesdata")

	public String updatenotesdata(@ModelAttribute note note, @RequestParam("idd") int id ) {
		
		 user_service.updatesingle(id, note);
		
		return "redirect:/user/note";
	}
	
	
}
	
	
	
	
	
	

