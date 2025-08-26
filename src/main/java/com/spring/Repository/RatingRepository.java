package com.spring.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.spring.Entity.Presentation;
import com.spring.Entity.Rating;

public interface RatingRepository extends JpaRepository<Rating, Integer> {

	Rating findBypresentation(Presentation pre);

	@Query("SELECT AVG(r.totalScore) FROM Rating r WHERE r.presentation.pid = :presentationId")
	Double findAverageTotalScoreByPresentationId(@Param("presentationId") Integer presentationId);

	@Query("select avg(r.liveliness) from Rating r where r.presentation.pid=:presentationId ")
	Integer findAverageLivelnessByPresentationId(@Param(value = "presentationId") Integer presentationId);

}
