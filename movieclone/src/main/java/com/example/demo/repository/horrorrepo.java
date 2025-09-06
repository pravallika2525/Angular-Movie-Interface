package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.horror;
@Repository
public interface horrorrepo extends JpaRepository<horror, Integer> {

}
