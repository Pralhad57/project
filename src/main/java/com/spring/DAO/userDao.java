package com.spring.DAO;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.spring.DTO.PresentationRespDto;
import com.spring.Entity.Presentation;
import com.spring.Entity.User;
import com.spring.Repository.userRepository;

@Repository
public class userDao {
	@Autowired
	private userRepository userRepository;

	public boolean findByMail(String mail) {
		// TODO Auto-generated method stub
		return userRepository.findBymail(mail).isPresent();
	}

	public void SaveUser(User user) {

		userRepository.save(user);
	}

	public boolean findBymailAndPassword(String mail, String password) {
		// TODO Auto-generated method stub
		return userRepository.findBymailAndPassword(mail, password).isPresent();
	}

	public Optional<User> findByMail1(String mail) {
		// TODO Auto-generated method stub
		return userRepository.findBymail(mail);
	}

	public List<User> findAll() {
		// TODO Auto-generated method stub
		return userRepository.findAll();
	}

	public Optional<User> findByuid(Integer uid) {
		return userRepository.findById(uid);

	}

	public User findByuid1(Integer uid) {
		return userRepository.findById(uid).get();

	}

	public User findByMail2(String mail) {
		// TODO Auto-generated method stub
		return userRepository.findBymail(mail).get();
	}

	public List<PresentationRespDto> getPresentationResponseList(List<Presentation> presentation) {
		List<PresentationRespDto> presrdto = new ArrayList<PresentationRespDto>();
		for (Presentation p1 : presentation) {
			PresentationRespDto rdto = new PresentationRespDto();
			BeanUtils.copyProperties(p1, rdto);
			presrdto.add(rdto);
		}
		return presrdto;
	}

	public Optional<Presentation> findpresentationById(Integer pid) {
		// TODO Auto-generated method stub
		return userRepository.findPresentationById(pid);
	}

}
