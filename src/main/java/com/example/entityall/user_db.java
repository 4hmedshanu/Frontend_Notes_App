package com.example.entityall;

import java.util.ArrayList;
import java.util.List;


public class user_db {
	private int id;
	private String name;
	private String email;
	private String password;
	private String role;
	private List<note> notes = new ArrayList();
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public List<note> getNotes() {
		return notes;
	}
	public void setNotes(List<note> notes) {
		this.notes = notes;
	}
	public user_db(int id, String name, String email, String password, String role, List<note> notes) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.password = password;
		this.role = role;
		this.notes = notes;
	}
	@Override
	public String toString() {
		return "user_db [id=" + id + ", name=" + name + ", email=" + email + ", password=" + password + ", role=" + role
				+ ", notes=" + notes + "]";
	}
	public user_db() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
}
