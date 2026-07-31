package com.mits.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class HandlingExc {
@ExceptionHandler(InvalidIdException.class)
public ResponseEntity<?> idinvalid(InvalidIdException exc){
	return new ResponseEntity<>(exc.getMessage(),HttpStatus.NOT_FOUND);
}
}
