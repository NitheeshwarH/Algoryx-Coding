package com.mits.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

import com.mits.Exception.InvalidIdException;
import com.mits.model.Problem;
import com.mits.repository.ProblemRepo;

@Service
public class ProblemService {
    @Autowired 
	private ProblemRepo repo;

	 public void save(Problem p) {
		 repo.save(p);
	 }

	 public List<Problem> getAll() {
		// TODO Auto-generated method stub
		return repo.findAll();
	 }

	 public Problem getProb(int i) {
		return repo.findById(i).orElseThrow(()->new InvalidIdException("id  not found"));
	 }

	 public void delete(Problem p) {
		// TODO Auto-generated method stub
		repo.delete(p);
	 }

	 public List<Problem> getByDiff(String lvl) {
		// TODO Auto-generated method stub
		 
		return repo.findAllByDifficulty(lvl);
	 }

	 public List<Problem> getByTitle(String title) {
		// TODO Auto-generated method stub
		 
		return repo.findByTitleContains(title);
	 }

	 public List<Problem> getByTags(String tag) {
		// TODO Auto-generated method stub
		return repo.findByTagsContains(tag);
	 }

	 public Page<Problem> getByPage(int page, int size) {
		Pageable p=PageRequest.of(page, size);
		return repo.findAll(p);
	 }
}
