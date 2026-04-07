package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.Dto.LoginRequest;
import com.example.demo.Entity.LoginEntity;
import com.example.demo.Repository.LoginRepository;
import com.example.demo.Security.JwtUtil;

@Service
public class LoginService {
  
	@Autowired
	private JwtUtil jwtUtil;
	
	@Autowired 
	private LoginRepository repo;

	@Autowired
	private PasswordEncoder passwordEncoder;
	
	public LoginEntity saveUser(LoginEntity data) {
		
		String pass= passwordEncoder.encode(data.getPassword());
		data.setPassword(pass);
		return repo.save(data);
	}
   
	public String loginUser(LoginRequest data) {
		LoginEntity temp=repo.findByUsername(data.getUsername());
	    String pass2=(temp.getPassword());
		if(passwordEncoder.matches(data.getPassword(),pass2)){
		return jwtUtil.generateToken(data.getUsername());
		}
		
		return "invalid Username";
	} 
	
	
	
	
}
