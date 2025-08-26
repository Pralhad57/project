package com.spring.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RatingDto {

	private Integer rid;

	private Integer communication;

	private Integer confidance;

	private Integer usageProps;

	private Integer content;

	private Integer interaction;

	private Integer liveliness;

	private Double totalScore;

}
