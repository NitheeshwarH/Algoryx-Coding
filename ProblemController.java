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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mits.model.Problem;
import com.mits.service.ProblemService;

@RestController
@RequestMapping("api/problems")
public class ProblemController {
	@Autowired
	ProblemService service;
	@PostMapping
	public ResponseEntity<?> addprob(@RequestBody Problem p){
		service.save(p);
		return new ResponseEntity<>(p,HttpStatus.CREATED);
	}
	@GetMapping
	public ResponseEntity<?> getAll(){
		List<Problem> li=service.getAll();
		return new ResponseEntity<>(li,HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> getById(@PathVariable int id){
		return new ResponseEntity<>(service.getProb(id),HttpStatus.OK);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<?> editById(@PathVariable int id,@RequestBody Problem tmp){
		Problem p=service.getProb(id);
		p.setId(tmp.getId());
		p.setConstraints(tmp.getConstraints());
		p.setTags(tmp.getTags());
		p.setDescription(tmp.getDescription());
		p.setDifficulty(tmp.getDifficulty());
		p.setExplanation(tmp.getExplanation());
		p.setInputFormat(tmp.getInputFormat());
		p.setMaxMemoryLimit(tmp.getMaxMemoryLimit());
		p.setOutputFormat(tmp.getOutputFormat());
		p.setSampleInput(tmp.getSampleInput());
		p.setSampleOutput(tmp.getSampleOutput());
		p.setMaxTimeLimit(tmp.getMaxTimeLimit());
		p.setTitle(tmp.getTitle());
		service.save(p);
		return new ResponseEntity<>(p,HttpStatus.OK);	
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> dlte(@PathVariable int id){
		Problem p=service.getProb(id);
		service.delete(p);
		return new ResponseEntity<>("Deleted Successfully",HttpStatus.OK);
	}
	
	@GetMapping("difficulty/{level}")
	public ResponseEntity<?> filter1(@PathVariable String level){
		List<Problem> li=service.getByDiff(level);
		return new ResponseEntity<>(li,HttpStatus.OK);
	}
	
	@GetMapping("search")
	public ResponseEntity<?> filter2(@RequestParam String title){
		List<Problem> li=service.getByTitle(title);
		return new ResponseEntity<>(li,HttpStatus.OK);
	}
	
	@GetMapping("tags/{tag}")
	public ResponseEntity<?> filter3(@PathVariable String tag){
		List<Problem> li=service.getByTags(tag);
		return new ResponseEntity<>(li,HttpStatus.OK);
	}
	
	@GetMapping("page")
	public ResponseEntity<?> pages(@RequestParam int page,@RequestParam int size){
		return new ResponseEntity<>(service.getByPage(page,size),HttpStatus.OK);
	}
	
	
}
