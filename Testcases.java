package com.mits.model;

import org.aspectj.weaver.patterns.TypePatternQuestions.Question;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Testcases {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Integer id;
private String input;
private String expectedOutput;
private Boolean hidden;
@ManyToOne
@JoinColumn(name="question_id")
private Problem question;

}
