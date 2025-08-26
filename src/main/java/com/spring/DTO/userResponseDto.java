package com.spring.DTO;

import com.spring.Enum.Role;
import com.spring.Enum.Status;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class userResponseDto {

	private String name;

	private String mail;

	private Long phone;

	private Status status;

	private Role role;

}
