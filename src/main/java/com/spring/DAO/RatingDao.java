package com.spring.DAO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.spring.DTO.RatingDto;
import com.spring.Entity.Presentation;
import com.spring.Entity.Rating;
import com.spring.Repository.RatingRepository;

@Repository
public class RatingDao {
	@Autowired
	private RatingRepository Rrepo;

	public void saveRating(Rating rate) {
		Rrepo.save(rate);
	}

	public Rating findBypresentation(Presentation pre) {
		// TODO Auto-generated method stub
		return Rrepo.findBypresentation(pre);
	}

	public Double findAverageTotalScoreByPresentationId(Integer presentationId) {
		return Rrepo.findAverageTotalScoreByPresentationId(presentationId);
	}

	public Integer findAverageLivelnessByPresentationId(Integer presentationId) {
		// TODO Auto-generated method stub
		return Rrepo.findAverageLivelnessByPresentationId(presentationId);
	}

	public Double totalScore(RatingDto dto) {
		// add more variables to rating class
		Double total1 = ((double) (dto.getLiveliness() + (double) dto.getUsageProps() + (double) dto.getCommunication()
				+ (double) dto.getContent() + (double) dto.getInteraction() + (double) dto.getConfidance()) / 6);

		return total1;
	}

}
