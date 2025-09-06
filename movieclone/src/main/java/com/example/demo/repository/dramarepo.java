package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.drama;

@Repository
public interface dramarepo extends JpaRepository<drama, Integer> {

}
