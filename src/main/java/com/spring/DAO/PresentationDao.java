package com.spring.DAO;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.spring.Entity.Presentation;
import com.spring.Repository.PresentationRepository;

@Repository
public class PresentationDao {
	@Autowired
	private PresentationRepository pRpo;

	public void SavePresentation(Presentation p1) {
		pRpo.save(p1);
	}

	public Presentation findBypid(Integer pid) {
		// TODO Auto-generated method stub
		return pRpo.findById(pid).get();
	}

	public Optional<Presentation> findBypid1(Integer pid) {
		// TODO Auto-generated method stub
		return pRpo.findById(pid);
	}

	public double findAveragePresentationRatingOfStudent(Integer userId) {
		return pRpo.findAveragePresentationRatingOfStudent(userId);
	}

}
