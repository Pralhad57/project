package com.spring.DTO;

import com.spring.Enum.Role;
import com.spring.Enum.Status;

import io.micrometer.common.lang.NonNull;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class userDto {

	@NonNull
	private String name;

	@Email(message = "mail is mandatory")
	private String mail;

	@NotNull
	private Long phone;

	@Size(min = 5, message = "password should be minimum of 5 letters")
	private String password;

	@NotNull
	private Status status;

	@NotNull
	private Role role;

	private Double UserTotalScore;
}
