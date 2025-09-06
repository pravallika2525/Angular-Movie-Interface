package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.movie2025;

@Repository
public interface movie2025repo  extends JpaRepository<movie2025, Integer>{

}
