package com.spring.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.spring.Entity.Presentation;

public interface PresentationRepository extends JpaRepository<Presentation, Integer> {

	@Query("SELECT AVG(p.userTotalscore)  FROM Presentation p WHERE p.user.uid=:userId")
	Double findAveragePresentationRatingOfStudent(@Param("userId") Integer userId);

}