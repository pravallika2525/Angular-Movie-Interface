package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class movie2025 {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String image;
	private String moviename;
	private String year;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getImage() {
		return image;
	}
	public void setImage(String image) {
		this.image = image;
	}
	public String getMoviename() {
		return moviename;
	}
	public void setMoviename(String moviename) {
		this.moviename = moviename;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public movie2025(int id, String image, String moviename, String year) {
		super();
		this.id = id;
		this.image = image;
		this.moviename = moviename;
		this.year = year;
	}
	public movie2025() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
