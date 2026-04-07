package com.example.test.Dto;

public class LoginRequest {


	private String name;
	private String password;
	public String getUserName() {
		return name;
	}
	public void setUserName(String userName) {
		this.name = userName;
	}
	
	public String getPassword() {
		
		return password;
	}
	public void setPassword(String Password) {
		this.password = Password;
	}
	
	
}
