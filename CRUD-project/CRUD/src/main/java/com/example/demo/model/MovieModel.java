package com.example.demo.model;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;
@Entity
@Data
@Table(name = "First_100_Movie")
public class MovieModel {

	@Id
	private String id;
	
	private String title;
	private String year;
	private String starRating;
	private String duration;
	private String guidanceRating;
	@Override
	public String toString() {
		return "MovieModel [title=" + title + ", year=" + year + ", starRating=" + starRating + ", duration=" + duration + ", guidanceRating=" + guidanceRating +"]";
	}
}