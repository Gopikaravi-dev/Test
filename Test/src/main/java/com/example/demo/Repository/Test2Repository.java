package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.Test2Entity;
@Repository

public interface Test2Repository extends JpaRepository<Test2Entity, Long> {

	Test2Entity findAllById(Long id);
}
