package com.mits.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.JoinTable;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToMany;
import lombok.Data;
import jakarta.persistence.Entity;
import jakarta.persistence.*;
@Data
@Entity
public class Problem {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer id;
	private String title;
	@Lob
	private String description;      
	private String difficulty;
	private String constraints;
	private String inputFormat;
	private String outputFormat;
	private String sampleInput;
	private String sampleOutput;
	private String explanation;
	private String tags;
	private String maxTimeLimit;
	private String maxMemoryLimit;
	@ManyToMany
	@JoinTable(name="user_probs",
	joinColumns=@JoinColumn(name="user_id"),
	inverseJoinColumns=@JoinColumn(name="prob_id"))
	@JsonIgnore
	private List<User> users;
	@OneToMany(mappedBy = "question",
	           cascade = CascadeType.ALL,
	           orphanRemoval = true)
	@JsonIgnore
	private List<Submission> submissions;
	
	@OneToMany(mappedBy = "question",
	           cascade = CascadeType.ALL,
	           orphanRemoval = true)
	@JsonIgnore
	private List<Testcases> testcases;
}
