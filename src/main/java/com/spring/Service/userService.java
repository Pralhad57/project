package com.spring.Service;

import org.springframework.http.ResponseEntity;

import com.spring.DTO.PresentationDto;
import com.spring.DTO.RatingDto;
import com.spring.DTO.userDto;
import com.spring.DTO.userLoginDto;
import com.spring.Enum.Status;
import com.spring.ResponseStructure.ResponseStructure;

import jakarta.servlet.http.HttpServletRequest;

public interface userService {

	ResponseEntity<ResponseStructure<?>> RegisterUser(userDto udto);

	ResponseEntity<ResponseStructure<?>> loginUser(userLoginDto uLdto, HttpServletRequest req);

	ResponseEntity<ResponseStructure<?>> LoggedUserDetails(HttpServletRequest req);

	ResponseEntity<ResponseStructure<?>> AllUserDetails(HttpServletRequest req);

	ResponseEntity<ResponseStructure<?>> ChangeUserStatus(HttpServletRequest req, String mail, Status status);

	ResponseEntity<ResponseStructure<?>> AssignPresentationStudent(PresentationDto pDto, HttpServletRequest req,
			Integer uid);

	ResponseEntity<ResponseStructure<?>> updateStuPresentation(HttpServletRequest req, Integer pid);

	ResponseEntity<ResponseStructure<?>> SavetotalPreScore(HttpServletRequest req, Integer uid);

	ResponseEntity<ResponseStructure<?>> fetchStudentPresentationbyId(Integer pid, HttpServletRequest req);

	ResponseEntity<ResponseStructure<?>> fetchAllPresentationbyStudentId(HttpServletRequest req, Integer uid);

	ResponseEntity<ResponseStructure<?>> RatethePresentation(Integer uid, Integer pid, HttpServletRequest req,
			RatingDto rdto);

	ResponseEntity<ResponseStructure<?>> FetchRatingByPresentation(HttpServletRequest req, Integer pid);

	ResponseEntity<ResponseStructure<?>> findAverageTotalScoreByPresentationId(HttpServletRequest req, Integer pid);

	ResponseEntity<ResponseStructure<?>> findAveragePresentationRatingOfStudent(HttpServletRequest req, Integer pid);

}
