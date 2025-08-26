package com.spring.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.spring.DAO.PresentationDao;
import com.spring.DAO.RatingDao;
import com.spring.DAO.userDao;
import com.spring.DTO.PresentationDto;
import com.spring.DTO.PresentationRespDto;
import com.spring.DTO.RatingDto;
import com.spring.DTO.userDto;
import com.spring.DTO.userLoginDto;
import com.spring.DTO.userResponseDto;
import com.spring.Entity.Presentation;
import com.spring.Entity.Rating;
import com.spring.Entity.User;
import com.spring.Enum.PresentationStatus;
import com.spring.Enum.Role;
import com.spring.Enum.Status;
import com.spring.ResponseStructure.ResponseStructure;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Service
public class userServiceImp implements userService {
	@Autowired
	private userDao udao;
	@Autowired
	private PresentationDao pDao;
	@Autowired
	private RatingDao rDao;

	@Override
	public ResponseEntity<ResponseStructure<?>> RegisterUser(userDto udto) {
		boolean ispresent = udao.findByMail(udto.getMail());
		if (ispresent) {

			ResponseStructure<String> rs = new ResponseStructure<String>("Cannot Register With This Email",
					udto.getMail() + " is Already register", HttpStatus.BAD_REQUEST);
			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.BAD_REQUEST);
		} else {
			User user = new User();
			BeanUtils.copyProperties(udto, user);
			udao.SaveUser(user);
			ResponseStructure<String> rs = new ResponseStructure<String>("  Registered Sucessfully  ",
					"New User Register ", HttpStatus.OK);
			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.OK);
		}
	}

	@Override
	public ResponseEntity<ResponseStructure<?>> loginUser(userLoginDto uLdto, HttpServletRequest req) {
		// TODO Auto-generated method stub

		boolean ispresent = udao.findBymailAndPassword(uLdto.getMail(), uLdto.getPassword());
		User us = udao.findByMail2(uLdto.getMail());
		HttpSession session = req.getSession(true);
		User user1 = udao.findByMail2(uLdto.getMail());
		session.setAttribute("mail", uLdto.getMail());
		session.setAttribute("role", user1.getRole());
		session.setAttribute("uid", user1.getUid());
		if (ispresent && (Role.ADMIN == user1.getRole() || Role.STUDENT == user1.getRole())) {

			ResponseStructure<String> rs = new ResponseStructure<String>("Login Sucessfull ", "" + user1.getRole(),
					HttpStatus.OK);
			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.OK);
		} else {
			ResponseStructure<String> rs1 = new ResponseStructure<String>("Login failed ", "Invalid Credentials",
					HttpStatus.BAD_REQUEST);

			return new ResponseEntity<ResponseStructure<?>>(rs1, HttpStatus.BAD_REQUEST);
		}
	}

	@Override
	public ResponseEntity<ResponseStructure<?>> LoggedUserDetails(HttpServletRequest req) {

		HttpSession session = req.getSession(false);
		Role role1 = (Role) session.getAttribute("role");
		String mail = (String) session.getAttribute("mail");
		User user1 = udao.findByMail2(mail);
		session.setAttribute("uid", user1.getUid());
		boolean ispresent = udao.findByMail(mail);

		if (ispresent && (Role.STUDENT == role1 || Role.ADMIN == role1)) {
			User user = udao.findByMail1(mail).get();
			userResponseDto uRdto = new userResponseDto();
			BeanUtils.copyProperties(user, uRdto);
			ResponseStructure<userResponseDto> rs = new ResponseStructure<userResponseDto>(role1 + " Details are",
					uRdto, HttpStatus.OK);
			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.OK);

		} else {
			ResponseStructure<String> rs = new ResponseStructure<String>("Invalid Credentials", "Not found",
					HttpStatus.BAD_REQUEST);

			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.BAD_REQUEST);
		}
	}

	@Override
	public ResponseEntity<ResponseStructure<?>> AllUserDetails(HttpServletRequest req) {

		HttpSession session = req.getSession(false);
		Role role1 = (Role) session.getAttribute("role");

		if (Role.ADMIN == role1) {
			List<User> user = udao.findAll();
			ResponseStructure<List<User>> rs = new ResponseStructure<List<User>>("Users Details are", user,
					HttpStatus.OK);
			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.OK);

		} else if (Role.STUDENT == role1) {
			ResponseStructure<String> rs1 = new ResponseStructure<String>("Invalid Creadentials",
					"Admin Login  Required", HttpStatus.BAD_REQUEST);
			return new ResponseEntity<ResponseStructure<?>>(rs1, HttpStatus.BAD_REQUEST);

		} else {
			ResponseStructure<String> rs2 = new ResponseStructure<String>("Invalid Credentials", "Admin Login Required",
					HttpStatus.BAD_REQUEST);
			return new ResponseEntity<ResponseStructure<?>>(rs2, HttpStatus.BAD_REQUEST);
		}

	}

	@Override
	public ResponseEntity<ResponseStructure<?>> ChangeUserStatus(HttpServletRequest req, String mail, Status status) {

		HttpSession session = req.getSession(false);
		Role role1 = (Role) session.getAttribute("role");
		if (Role.ADMIN == role1) {
			User user = udao.findByMail1(mail).get();
			user.setStatus(status);
			udao.SaveUser(user);
			ResponseStructure<Status> rs = new ResponseStructure<Status>("Users Status Is changed to ",
					user.getStatus(), HttpStatus.OK);
			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.OK);
		} else {
			ResponseStructure<String> rs = new ResponseStructure<String>("Invalid Credentials", "Admin Login Required",
					HttpStatus.BAD_REQUEST);
			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.BAD_REQUEST);
		}
	}

	@Override
	public ResponseEntity<ResponseStructure<?>> AssignPresentationStudent(PresentationDto pDto, HttpServletRequest req,
			Integer uid) {

		HttpSession session = req.getSession(false);
		Role role1 = (Role) session.getAttribute("role");
		Optional<User> opt = udao.findByuid(uid);
		if (Role.ADMIN == role1 && opt.isPresent()) {
			User user = opt.get();
			Presentation p1 = new Presentation();
			BeanUtils.copyProperties(pDto, p1);
			p1.setUser(user);
			udao.SaveUser(user);
			pDao.SavePresentation(p1);
			ResponseStructure<String> rs = new ResponseStructure<String>("Users Presentation Is assigned ",
					"Presentation is added with pid  " + p1.getPid(), HttpStatus.OK);
			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.OK);

		} else {
			ResponseStructure<String> rs = new ResponseStructure<String>("Invalid Credentials", "Admin Login Required",
					HttpStatus.BAD_REQUEST);
			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.BAD_REQUEST);
		}
	}

	@Override
	public ResponseEntity<ResponseStructure<?>> updateStuPresentation(HttpServletRequest req, Integer pid) {

		HttpSession session = req.getSession(false);
		Role role1 = (Role) session.getAttribute("role");
		Presentation p1 = pDao.findBypid(pid);

		if (Role.STUDENT == role1 && p1.getPresentationstatus() == null
				|| p1.getPresentationstatus() == PresentationStatus.ASSIGNED) {

			p1.setPresentationstatus(PresentationStatus.ONGOING);
			pDao.SavePresentation(p1);

			ResponseStructure<String> rs = new ResponseStructure<String>("Users PresentationStatus Is Changed ",
					"PresentationStatus is changed to " + p1.getPresentationstatus(), HttpStatus.OK);
			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.OK);

		} else if (Role.STUDENT == role1 && p1.getPresentationstatus() == PresentationStatus.ONGOING) {

			p1.setPresentationstatus(PresentationStatus.COMPLETED);
			pDao.SavePresentation(p1);
			ResponseStructure<String> rs = new ResponseStructure<String>("Users PresentationStatus Is Changed ",
					"PresentationStatus is changed to " + p1.getPresentationstatus(), HttpStatus.OK);
			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.OK);

		} else if (Role.STUDENT == role1 && p1.getPresentationstatus() == PresentationStatus.COMPLETED) {

			p1.setPresentationstatus(PresentationStatus.ASSIGNED);
			pDao.SavePresentation(p1);
			ResponseStructure<String> rs = new ResponseStructure<String>("Users PresentationStatus Is Changed ",
					"PresentationStatus is changed to " + p1.getPresentationstatus(), HttpStatus.OK);
			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.OK);

		} else {
			ResponseStructure<String> rs = new ResponseStructure<String>("Invalid Credentials",
					"student Login Required", HttpStatus.BAD_REQUEST);
			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.BAD_REQUEST);
		}

	}

	@Override
	public ResponseEntity<ResponseStructure<?>> SavetotalPreScore(HttpServletRequest req, Integer pid) {

		HttpSession session = req.getSession(false);
		Role role1 = (Role) session.getAttribute("role");
		Presentation p1 = pDao.findBypid(pid);

		if (Role.ADMIN == role1) {
			Rating rate = rDao.findBypresentation(p1);
			Double totalScore = rate.getTotalScore();
			p1.setUserTotalscore(totalScore);
			pDao.SavePresentation(p1);
			ResponseStructure<String> rs = new ResponseStructure<String>(" User Presentation TotalScore is Assigned ",
					"Presentation with TotalScore " + p1.getUserTotalscore(), HttpStatus.OK);
			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.OK);

		} else {
			ResponseStructure<String> rs = new ResponseStructure<String>("Invalid Credentials", "Admin Login Required",
					HttpStatus.BAD_REQUEST);
			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.BAD_REQUEST);
		}
	}

	@Override
	public ResponseEntity<ResponseStructure<?>> fetchStudentPresentationbyId(Integer pid, HttpServletRequest req) {

		HttpSession session = req.getSession(false);
		Role role1 = (Role) session.getAttribute("role");
		Optional<Presentation> opt = pDao.findBypid1(pid);
		Presentation p1 = opt.get();

		if (Role.ADMIN == role1 && opt.isPresent()) {

			PresentationRespDto prDto = new PresentationRespDto();
			BeanUtils.copyProperties(p1, prDto);

			ResponseStructure<PresentationRespDto> rs = new ResponseStructure<PresentationRespDto>(
					"Presentation Details are ", prDto, HttpStatus.OK);
			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.OK);

		} else {
			ResponseStructure<String> rs = new ResponseStructure<String>("Invalid Credentials", "Admin Login Required",
					HttpStatus.BAD_REQUEST);
			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.BAD_REQUEST);
		}
	}

	@Override
	public ResponseEntity<ResponseStructure<?>> fetchAllPresentationbyStudentId(HttpServletRequest req, Integer uid) {
		HttpSession session = req.getSession(false);
		Role role1 = (Role) session.getAttribute("role");

		User user = udao.findByuid1(uid);
		if (Role.ADMIN == role1) {
			List<Presentation> presentation = user.getPresentation();
			List<PresentationRespDto> presrdto = udao.getPresentationResponseList(presentation);
			ResponseStructure<List<PresentationRespDto>> rs = new ResponseStructure<List<PresentationRespDto>>(
					"List of Presentation ", presrdto, HttpStatus.OK);
			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.OK);

		} else {
			ResponseStructure<String> rs = new ResponseStructure<String>("Invalid Credentials", "Admin Login Required",
					HttpStatus.BAD_REQUEST);
			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.BAD_REQUEST);
		}
	}

	@Override
	public ResponseEntity<ResponseStructure<?>> RatethePresentation(Integer uid, Integer pid, HttpServletRequest req,
			RatingDto rdto) {
		HttpSession session = req.getSession(false);
		Role role1 = (Role) session.getAttribute("role");
		Optional<Presentation> opt1 = pDao.findBypid1(pid);
		Optional<User> opt2 = udao.findByuid(uid);
		Rating rate1 = rDao.findBypresentation(opt1.get());
		if (Role.ADMIN == role1 && opt1.isPresent() && rate1 != null) {
			ResponseStructure<String> rs = new ResponseStructure<String>("Rating Cannot Be Assigned",
					" Rating is already present  ", HttpStatus.BAD_REQUEST);

			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.BAD_REQUEST);
		} else if (Role.ADMIN == role1 && opt1.isPresent()) {
			Presentation pre = opt1.get();
			User user1 = opt2.get();
			Rating rate = new Rating();
			Double totalScore = rDao.totalScore(rdto);
			String formatted = String.format("%.3g", totalScore);
			Double finalScore = Double.valueOf(formatted);
			rdto.setTotalScore(finalScore);
			BeanUtils.copyProperties(rdto, rate);
			rate.setUser(user1);
			rate.setPresentation(pre);
			rDao.saveRating(rate);
			ResponseStructure<String> rs = new ResponseStructure<String>("Rating is Assigned",
					" rating is saved with rid  " + rate.getRid(), HttpStatus.OK);
			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.OK);
		}

		else {
			ResponseStructure<String> rs = new ResponseStructure<String>("Invalid Credentials", "rating not found",
					HttpStatus.BAD_REQUEST);
			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.OK);
		}

	}

	@Override
	public ResponseEntity<ResponseStructure<?>> FetchRatingByPresentation(HttpServletRequest req, Integer pid) {
		HttpSession session = req.getSession(false);
		Role role1 = (Role) session.getAttribute("role");
		Presentation pre = pDao.findBypid(pid);
		if (Role.ADMIN == role1) {
			Rating rate = rDao.findBypresentation(pre);
			RatingDto rate1 = new RatingDto();
			BeanUtils.copyProperties(rate, rate1);
			ResponseStructure<RatingDto> rs = new ResponseStructure<RatingDto>("Rating Are Fetched", rate1,
					HttpStatus.OK);
			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.OK);
		} else {
			ResponseStructure<String> rs = new ResponseStructure<String>("Invalid Credentials", "Not found",
					HttpStatus.BAD_REQUEST);

			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.BAD_REQUEST);
		}
	}

	@Override
	public ResponseEntity<ResponseStructure<?>> findAverageTotalScoreByPresentationId(HttpServletRequest req,
			Integer presentationId) {
		HttpSession session = req.getSession(false);
		Role role1 = (Role) session.getAttribute("role");
		if (Role.ADMIN == role1) {
			Double averageTotalScoreByPresentationId = rDao.findAverageTotalScoreByPresentationId(presentationId);
			ResponseStructure<Double> rs = new ResponseStructure<Double>("AvgRating Are Fetched",
					averageTotalScoreByPresentationId, HttpStatus.OK);
			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.OK);
		} else {
			ResponseStructure<String> rs = new ResponseStructure<String>("Invalid Credentials", "Not found",
					HttpStatus.BAD_REQUEST);
			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.BAD_REQUEST);
		}
	}

	@Override
	public ResponseEntity<ResponseStructure<?>> findAveragePresentationRatingOfStudent(HttpServletRequest req,
			Integer uid) {
		HttpSession session = req.getSession(false);
		Role role1 = (Role) session.getAttribute("role");
		if (Role.ADMIN == role1) {
			User user1 = udao.findByuid1(uid);
			Double averagePresentationRatingOfStudent = pDao.findAveragePresentationRatingOfStudent(uid);

			String formatted = String.format("%.2g", averagePresentationRatingOfStudent);
			Double finalScore = Double.valueOf(formatted);
			user1.setUserTotalScore(finalScore);
			udao.SaveUser(user1);
			ResponseStructure<Double> rs = new ResponseStructure<Double>("Presentation Score of " + user1.getName(),
					finalScore, HttpStatus.OK);
			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.OK);
		} else {
			ResponseStructure<String> rs = new ResponseStructure<String>("Invalid Credentials", "Not found",
					HttpStatus.BAD_REQUEST);
			return new ResponseEntity<ResponseStructure<?>>(rs, HttpStatus.BAD_REQUEST);
		}

	}

}
