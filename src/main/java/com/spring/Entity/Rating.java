package com.spring.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Rating {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer rid;

	@Column(nullable = false)
	private Integer communication;

	@Column(nullable = false)
	private Integer confidance;

	@Column(nullable = false)
	private Integer usageProps;

	@Column(nullable = false)
	private Integer content;

	@Column(nullable = false)
	private Integer interaction;

	@Column(nullable = false)
	private Integer liveliness;

	private Double totalScore;

	@ManyToOne
	private User user;

	@ManyToOne
	private Presentation presentation;

}
