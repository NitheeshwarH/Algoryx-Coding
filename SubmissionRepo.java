package com.mits.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mits.model.Submission;
import com.mits.model.User;

import java.util.List;

@Repository
public interface SubmissionRepo extends JpaRepository<Submission,Integer>{
	List<Submission> findByUser(User user);
	List<Submission> findByUser_Id(int userid);
	List<Submission> findByQuestion_Id(int problemId);
	List<Submission> findByUser_IdAndQuestion_Id(int u, int p);

}
