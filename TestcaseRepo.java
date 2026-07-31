package com.mits.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mits.model.Problem;
import com.mits.model.Testcases;

@Repository
public interface TestcaseRepo extends JpaRepository<Testcases,Integer>{

	List<Testcases> findByQuestion_Id(int problemId);


}
