package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.action;

@Repository
public interface actionrepo extends JpaRepository<action, Integer>{

}
