package com.reborn.models;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Course {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@JsonProperty("_id") // While sending the data as JSON, it will rename the property as specified
	private Long id; 
	
	@Column(length = 100, nullable = false)
	private String name;
	
	@Column(length = 20, nullable = false)
	private String category;
	
}
