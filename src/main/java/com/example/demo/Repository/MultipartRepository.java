package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.MultipartEntity;

@Repository
public interface MultipartRepository extends JpaRepository<MultipartEntity, Long> {


}
  