package com.mits.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

import com.mits.Exception.InvalidIdException;
import com.mits.model.Submission;
import com.mits.model.User;
import com.mits.repository.SubmissionRepo;
import com.mits.repository.UserRepo;

@Service
public class UserService {
	@Autowired
  UserRepo repo;
	public void save(User u) {
		repo.save(u);	
	}
	public User getByEmail(String email) {
		return repo.findByEmail(email);
	}
	public List<User> getAll() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}
	public User getById(int id) {
		return repo.findById(id).orElseThrow(()->new InvalidIdException("Id Not Found"));
	}
	public void delById(int id) {
		repo.deleteById(id);
	}
}
