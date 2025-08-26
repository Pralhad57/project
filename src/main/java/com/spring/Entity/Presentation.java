package com.spring.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.spring.Enum.PresentationStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Presentation {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pid;

	@JoinColumn
	@ManyToOne
	@JsonIgnore
	private User user;

	@Column(nullable = false)
	private String course;

	@Column(nullable = false)
	private String topic;

	@Enumerated(EnumType.STRING)
	private PresentationStatus Presentationstatus = PresentationStatus.ASSIGNED;

	private Double userTotalscore;

}
