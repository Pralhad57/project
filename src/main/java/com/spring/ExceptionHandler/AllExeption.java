package com.spring.ExceptionHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AllExeption {

	@ExceptionHandler(Exception.class)
	public ResponseEntity<?> exception(Exception ex) {
		System.out.println("this is from exception handler");

		List<String> rs = new ArrayList<String>();
		rs.add("error msg" + ex.getMessage());
		rs.add("Class" + ex.getClass());
		rs.add("trace" + ex.getStackTrace());

		return new ResponseEntity<>(rs, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(NullPointerException.class)
	public ResponseEntity<?> Nullpointerexception(NullPointerException ex) {
		System.out.println("" + ex.getStackTrace());

		return new ResponseEntity<String>("Session is Not Started or Value is Null", HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(NoSuchElementException.class)
	public ResponseEntity<?> Nullpointerexception(NoSuchElementException ex) {
		System.out.println("" + ex.getStackTrace());

		return new ResponseEntity<String>("The Value Is not Assigned", HttpStatus.BAD_REQUEST);
	}

}
