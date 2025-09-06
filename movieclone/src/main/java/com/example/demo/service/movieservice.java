package com.example.demo.service;

import java.util.List;

import com.example.demo.model.action;
import com.example.demo.model.drama;
import com.example.demo.model.horror;
import com.example.demo.model.movie2025;
import com.example.demo.model.recent;
import com.example.demo.model.trending;

public interface movieservice {
	
	List<action> addaction(List<action> ac);
    List<action> getaction();
    
    

        List<drama> addDrama(List<drama> d);
        List<drama> getDrama();

        List<horror> addHorror(List<horror> h);
        List<horror> getHorror();

        List<recent> addRecent(List<recent> rc);
        List<recent> getRecent();

        List<trending> addTrending(List<trending> t);
        List<trending> getTrending();

        List<movie2025> addMovie2025(List<movie2025> mv);
        List<movie2025> getMovie2025();
}
