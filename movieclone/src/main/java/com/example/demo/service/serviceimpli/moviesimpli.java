package com.example.demo.service.serviceimpli;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.action;
import com.example.demo.model.drama;
import com.example.demo.model.horror;
import com.example.demo.model.movie2025;
import com.example.demo.model.recent;
import com.example.demo.model.trending;
import com.example.demo.repository.actionrepo;
import com.example.demo.repository.dramarepo;
import com.example.demo.repository.horrorrepo;
import com.example.demo.repository.movie2025repo;
import com.example.demo.repository.recentrepo;
import com.example.demo.repository.trendingrepo;
import com.example.demo.service.movieservice;

@Service
public class moviesimpli implements movieservice {
	@Autowired
	actionrepo ar;
	@Autowired
	dramarepo dr;
	@Autowired
	recentrepo rr;
	@Autowired
	trendingrepo tr;
	@Autowired
	horrorrepo hr;
	@Autowired
	movie2025repo mr;

	@Override
	public List<action> addaction(List<action> ac) {
		
		return ar.saveAll(ac);
	}

	@Override
	public List<action> getaction() {
		
		return ar.findAll();
	}

	@Override
	public List<drama> addDrama(List<drama> d) {
		
		return dr.saveAll(d);
	}

	@Override
	public List<drama> getDrama() {
		
		return dr.findAll();
	}

	@Override
	public List<horror> addHorror(List<horror> h) {
		// TODO Auto-generated method stub
		return hr.saveAll(h);
	}

	@Override
	public List<horror> getHorror() {
		
		return hr.findAll();
	}

	@Override
	public List<recent> addRecent(List<recent> rc) {
		
		return rr.saveAll(rc);
	}

	@Override
	public List<recent> getRecent() {
		
		return rr.findAll();
	}

	@Override
	public List<trending> addTrending(List<trending> t) {
	
		return tr.saveAll(t);
	}

	@Override
	public List<trending> getTrending() {
		
		return tr.findAll();
	}

	@Override
	public List<movie2025> addMovie2025(List<movie2025> mv) {
		
		return mr.saveAll(mv);
	}

	@Override
	public List<movie2025> getMovie2025() {
		
		return mr.findAll();
	}

}
