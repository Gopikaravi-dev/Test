package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Dto.LoginRequest;
import com.example.demo.Entity.LoginEntity;
import com.example.demo.Service.LoginService;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private LoginService serv;

	@PostMapping("/saveuser")
	public LoginEntity saveUserData(@RequestBody LoginEntity data) {
		return serv.saveUser(data);
	}
	
	@PostMapping("/login")
	public String loginUser(@RequestBody LoginRequest data) {	
		return serv.loginUser(data);
	}
}
