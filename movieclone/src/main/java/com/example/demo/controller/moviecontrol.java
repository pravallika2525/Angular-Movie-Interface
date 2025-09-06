package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.action;
import com.example.demo.model.drama;
import com.example.demo.model.horror;
import com.example.demo.model.movie2025;
import com.example.demo.model.recent;
import com.example.demo.model.trending;
import com.example.demo.service.serviceimpli.moviesimpli;

@RestController
@RequestMapping("api/v1")
@CrossOrigin("http://localhost:4200")
public class moviecontrol {
	@Autowired
	moviesimpli msi;
	
	@PostMapping("/insert")
	public List<action> addingaction(@RequestBody List<action> ac){
		return msi.addaction(ac);	
	}
	
	@GetMapping("/get")
	public List<action> getaction(){
		return msi.getaction();	
	}
	
	
	
	@PostMapping("/insertdrama")
	public List<drama> addingdrama(@RequestBody List<drama> d){
		return msi.addDrama(d)	;
	}
	
	@GetMapping("/getdrama")
	public List<drama> getdrama(){
		return msi.getDrama();	
	}
	
	
	@PostMapping("/inserthorror")
	public List<horror> addinghorror(@RequestBody List<horror> h){
	    return msi.addHorror(h);
	}

	@GetMapping("/gethorror")
	public List<horror> gethorror(){
	    return msi.getHorror();	
	}

	
	
	@PostMapping("/inserttrend")
	public List<trending> addingtrending(@RequestBody List<trending> t){
	    return msi.addTrending(t);
	}

	@GetMapping("/gettrend")
	public List<trending> gettrending(){
	    return msi.getTrending();	
	}

	
	@PostMapping("/insertrecent")
	public List<recent> addingrecent(@RequestBody List<recent> rc){
	    return msi.addRecent(rc);
	}

	@GetMapping("/getrecent")
	public List<recent> getrecent(){
	    return msi.getRecent();	
	}

	
	@PostMapping("/insert2025")
	public List<movie2025> addingmovie2025(@RequestBody List<movie2025> mv){
	    return msi.addMovie2025(mv);
	}

	@GetMapping("/get2025")
	public List<movie2025> getmovie2025(){
	    return msi.getMovie2025();	
	}


}
