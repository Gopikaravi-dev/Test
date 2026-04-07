//package com.example.demo.Service;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.example.demo.Entity.RamyaEntity;
//import com.example.demo.Repository.RamyaRepository;
//
//@Service
//public class RamyaService {
//
//	@Autowired
//	private RamyaRepository repo;
//	
//	public String login(RamyaEntity data) {
//		
//		RamyaEntity temp=repo.findByName(data.getName());
//		
//		if(temp.getName()!=" ") {
//			return "Valid User";
//		}
//		return "Invalid user";
//	}
//	
//}
//  