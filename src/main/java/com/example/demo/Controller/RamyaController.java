package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.RamyaEntity;
import com.example.demo.Service.RamyaService;

@RestController
@RequestMapping("/ramya")
@CrossOrigin("http://localhost:5173")
public class RamyaController {  
	
	@Autowired
	private RamyaService serv;

	@PostMapping("/login")
	public String login(@RequestBody RamyaEntity data) {
		System.out.println("hello");
		return serv.login(data);
		
	}
	
}
