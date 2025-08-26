package com.spring.Entity;

import java.util.List;

import com.spring.Enum.Role;
import com.spring.Enum.Status;

import io.micrometer.common.lang.NonNull;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "users")
public class User {
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private Integer uid;

	@NonNull
	private String name;

	@Email(message = "mail is mandatory")
	private String mail;

	@NotNull
	private Long phone;

	@Size(min = 5, message = "password should be minimum of 5 letters")
	private String password;

	@OneToMany(mappedBy = "user")

	private List<Presentation> presentation;

	@NotNull
	@Enumerated(EnumType.STRING)
	private Status status;

	@NotNull
	@Enumerated(EnumType.STRING)
	private Role role;

	private Double UserTotalScore;

}
