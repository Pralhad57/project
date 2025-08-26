package com.spring.DTO;

import com.spring.Enum.Role;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class userLoginDto {

	@Email(message = "mail is mandatory")
	private String mail;

	@Size(min = 5, message = "password should be minimum of 5 letters")
	private String password;

	private Role role;
}
