package com.mits.contoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mits.dto.SubmissionRequestDTO;
import com.mits.dto.SubmissionResponseDTO;
import com.mits.service.SubmissionService;

@RestController
@RequestMapping("api/submissions")
public class SubmissionController {
@Autowired
SubmissionService service;

   @GetMapping
   public ResponseEntity<?> getAll(){
	   return new ResponseEntity<>(service.getAll(),HttpStatus.OK);
   }
   
   @PostMapping("/run")
   public ResponseEntity<SubmissionResponseDTO> runSubmission(
           @RequestBody SubmissionRequestDTO request) {

       SubmissionResponseDTO response = service.runSubmission(request);

       return new ResponseEntity<>(response, HttpStatus.OK);
   }
   
   @GetMapping("{id}")
   public ResponseEntity<?> getById(@PathVariable int id){
	   return new ResponseEntity<>(service.getById(id),HttpStatus.OK);
	   
   }
   
   @GetMapping("/user/{userId}")
   public ResponseEntity<?> getByUser(@PathVariable int userId){
	   return new ResponseEntity<>(service.getByUser(userId),HttpStatus.OK);
   }
   
   @GetMapping("/problem/{problemId}")
   public ResponseEntity<?> getByProbs(@PathVariable int problemId){
	   return new ResponseEntity<>(service.getByProbid(problemId),HttpStatus.OK);
   }
   
   @GetMapping("/user/{userId}/problem/{problemId}")
   public ResponseEntity<?> getByuserAndProbs(@PathVariable int userId,@PathVariable int problemId){
	   return new ResponseEntity<>(service.getByUserAndProb(userId,problemId),HttpStatus.OK);
   }
}
