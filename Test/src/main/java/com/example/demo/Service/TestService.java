package com.example.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Test2Entity;
import com.example.demo.Entity.TestEntity;
import com.example.demo.Repository.Test2Repository;
import com.example.demo.Repository.TestRepository;

@Service
public class TestService {
    @Autowired
	private TestRepository repo;
    
    @Autowired
    private Test2Repository repo2;
	
	public List<TestEntity> getAllData() {
	
		return repo.findAll();
	}

	public TestEntity saveData(TestEntity data) {
		return 	repo.save(data);
		
	}
	
//	@SuppressWarnings("deprecation")
	public TestEntity getDataById(Long id) {
		  return repo.findAllById(id);
//		return repo.getById(id);
	}
   
	public TestEntity updateById(Long id, TestEntity data) {
         TestEntity temp=repo.findAllById(id);
		
            temp.setName(data.getName());
            temp.setAge(data.getAge());
            temp.setDepartment(data.getDepartment());
    		temp.setEmail(data.getEmail());
       
	  return repo.save(temp);
	}

	public void removeData(Long id) {
		repo.deleteById(id); 
		
	}

	public Test2Entity saveData2(Test2Entity data2) {
		return repo2.save(data2);
	}

	public Test2Entity updateById2(Long id, Test2Entity data) {
		 Test2Entity temp = repo2.findAllById(id);
		
			     temp.setJob_title(data.getJob_title());
			     temp.setEmployee(data.getEmployee());
			     temp.setSalary(data.getSalary());
			     temp.setYearlySalary(data.getYearlySalary());
         return repo2.save(temp);
	}

	public List<Test2Entity> getAllData2() {
		
		return repo2.findAll(); 
	}
	

}
