package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.TestEntity;

@Repository
public interface TestRepository extends JpaRepository <TestEntity,Long>{

	TestEntity findAllById(Long id);

}
