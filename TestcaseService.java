package com.mits.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mits.Exception.InvalidIdException;
import com.mits.model.Problem;
import com.mits.model.Testcases;
import com.mits.repository.TestcaseRepo;

@Service
public class TestcaseService {
  @Autowired
  TestcaseRepo repo;

  public void save(Testcases t) {
	repo.save(t);
	
  }

  public List<Testcases> getAll() {
	// TODO Auto-generated method stub
	return repo.findAll();
  }

  public Testcases getById(int i) {
	// TODO Auto-generated method stub
	return repo.findById(i).orElseThrow(()->new InvalidIdException("Id Not Found"));
  }

  public List<Testcases> getAllProbs(int problemId) {
	// TODO Auto-generated method stub
	return repo.findByQuestion_Id(problemId);
  }

  public void delete(Testcases tst) {
	repo.delete(tst);
	
  }
}
