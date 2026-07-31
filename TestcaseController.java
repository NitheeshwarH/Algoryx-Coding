package com.mits.contoller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mits.model.Problem;
import com.mits.model.Testcases;
import com.mits.service.TestcaseService;

@RestController
@RequestMapping("api/testcases")
public class TestcaseController {
@Autowired
TestcaseService service;
    @PostMapping
    public ResponseEntity<?> save(@RequestBody Testcases t){
    	service.save(t);
    	return new ResponseEntity<>(t,HttpStatus.OK);
    }
    
    @GetMapping
    public ResponseEntity<?> getAll(){
    	return new ResponseEntity<>(service.getAll(),HttpStatus.OK);
    }
    
    @GetMapping("{id}")
    public ResponseEntity<?> getById(@PathVariable int i){
    	return new ResponseEntity<>(service.getById(i),HttpStatus.OK);
    }
    
    @GetMapping("problem/{problemId}")
    public ResponseEntity<?> getProbs(@PathVariable int problemId){
    	List<Testcases> li=service.getAllProbs(problemId);
		return new ResponseEntity<>(li,HttpStatus.OK);	
    }
    
    @PutMapping("{id}")
    public ResponseEntity<?> edit(@PathVariable int id,@RequestBody Testcases tmp){
    	Testcases tst=service.getById(id);
    	tst.setId(tmp.getId());
    	tst.setExpectedOutput(tmp.getExpectedOutput());
    	tst.setHidden(tmp.getHidden());
    	tst.setInput(tmp.getInput());
    	tst.setQuestion(tmp.getQuestion());
    	service.save(tst);
		return new ResponseEntity<>(tst,HttpStatus.OK);
    }
    
    @DeleteMapping("{id}")
    public ResponseEntity<?> del(@PathVariable int id){
    	Testcases tst=service.getById(id);
    	service.delete(tst);
    	return new ResponseEntity<>("SuccessfullyDeleted",HttpStatus.OK);
    }
    
}
