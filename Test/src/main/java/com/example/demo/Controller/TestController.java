package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Test2Entity;
import com.example.demo.Entity.TestEntity;
import com.example.demo.Service.TestService;

@RestController
@RequestMapping("/api/testing")
@CrossOrigin(origins = "http://localhost:5173")
public class TestController {

	@Autowired
	private TestService tserv;

	@GetMapping("/getall")
	public List<TestEntity> getData() {
		return tserv.getAllData();
	}

	@GetMapping("/{id}")
	public TestEntity getDataById(@PathVariable Long id) {
		return tserv.getDataById(id);
	}

	@PostMapping("/create")
	public TestEntity createData(@RequestBody TestEntity data) {
		return tserv.saveData(data);
	}

	@PutMapping("/update/{id}")
	public void updateData(@PathVariable Long id, @RequestBody TestEntity data) {
		tserv.updateById(id, data);
	}

	@DeleteMapping("/delete/{id}")
	public void deleteDate(@PathVariable Long id) {
		tserv.removeData(id);
	}
	
	//table 2
	
	@PostMapping("/create/t2")
	public Test2Entity createData2(@RequestBody Test2Entity data2) {
		return tserv.saveData2(data2);
	}

	@PutMapping("/update2/{id}")
	public void updateData2(@PathVariable Long id, @RequestBody Test2Entity data) {
		tserv.updateById2(id, data);
	}
	
	@GetMapping("/getall2")
	public List<Test2Entity> getData2() {
		return tserv.getAllData2();
	}
}
