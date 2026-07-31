package com.mits.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mits.model.Problem;
@Repository
public interface ProblemRepo extends JpaRepository<Problem,Integer>{
	List<Problem> findAllByDifficulty(String diff);
	List<Problem> findByTitleContains(String title);
	List<Problem> findAllByTags(String tag);
	
	List<Problem> findByTagsContains(String tag);
}
