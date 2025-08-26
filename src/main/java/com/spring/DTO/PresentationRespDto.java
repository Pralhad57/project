package com.spring.DTO;

import com.spring.Enum.PresentationStatus;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PresentationRespDto {

	private String course;

	@NotNull
	private String topic;

	@Enumerated(EnumType.STRING)
	private PresentationStatus Presentationstatus;

	private Double userTotalscore;

}
