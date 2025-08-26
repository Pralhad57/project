package com.spring.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.DTO.userDto;
import com.spring.DTO.userLoginDto;
import com.spring.ResponseStructure.ResponseStructure;
import com.spring.Service.userService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/user")
public class UserController {
	@Autowired
	private userService uservice;

//create a controller to register a user with its information and first check its email i.e it is already registered or not.
	@PostMapping("/RegisterUser")
	public ResponseEntity<ResponseStructure<?>> RegisterUser(@RequestBody userDto udto) {
		// System.out.println("triggered");
		return uservice.RegisterUser(udto);
	}

// create a controller so that user can login their account by its login id and password and also store details of active user
	@PostMapping("loginUser")
	public ResponseEntity<ResponseStructure<?>> loginUser(@RequestBody userLoginDto uLdto, HttpServletRequest req) {
		return uservice.loginUser(uLdto, req);
	}

// ceate an api to fetch the details of active logged user
	@GetMapping("/loggedUserdetails")
	public ResponseEntity<ResponseStructure<?>> LoggedUserDetails(HttpServletRequest req) {
		return uservice.LoggedUserDetails(req);
	}

//CREATE AN API TO LOGGED OUT THE USER AND END THE SESSION
	@GetMapping("/LoggedOut")
	public ResponseEntity<ResponseStructure<String>> UserLoggedOut(HttpServletRequest req) {
		HttpSession session = req.getSession(false);
		session.invalidate();
		ResponseStructure<String> rs = new ResponseStructure<String>("User Logged Out Sucessfully",
				"Try for register or Login", HttpStatus.OK);
		return new ResponseEntity<ResponseStructure<String>>(rs, HttpStatus.OK);
	}
}
