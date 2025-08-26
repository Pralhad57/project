package com.spring.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.spring.DTO.PresentationDto;
import com.spring.DTO.RatingDto;
import com.spring.Enum.Status;
import com.spring.ResponseStructure.ResponseStructure;
import com.spring.Service.userService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/admin")
public class AdminController {

	@Autowired
	private userService uservice;

	// 1)CREATE AN API SUCH THAT ADMINCAN GET ALL REGISTERED USERS
	@GetMapping("/AllUser")
	public ResponseEntity<ResponseStructure<?>> AllUserDetails(HttpServletRequest req) {
		return uservice.AllUserDetails(req);
	}

	// 2)CREATE AN API SUCH THAT ADMIN CAN ABLE TO CHANGE STATUS FROM ACTIVE TO
	// INACTIVE

	@PutMapping("/updateStatus")
	public ResponseEntity<ResponseStructure<?>> ChangeUserStatus(HttpServletRequest req, @RequestParam String mail,
			Status status) {
		return uservice.ChangeUserStatus(req, mail, status);
	}
	// PRESENTATAION
	// CREATE AN API WHERE ADMIN CAN ASSIGN THE PRESENTATION TO THE STUDENT WITH
	// STUDENT ID.

	@PostMapping("/assignPresentatio")
	public ResponseEntity<ResponseStructure<?>> AssignPresentationToStudent(@RequestBody PresentationDto pDto,
			HttpServletRequest req, @RequestParam Integer uid) {
		return uservice.AssignPresentationStudent(pDto, req, uid);
	}

	// CREATE AN API SUCH THAT ADMIN TO UPDATE STUDENT PRESENTATION STATUS.
	@PutMapping("/UpdatePresentationsStatus")
	public ResponseEntity<ResponseStructure<?>> updateStuPresentation(HttpServletRequest req,
			@RequestParam Integer pid) {
		return uservice.updateStuPresentation(req, pid);

	}

	// CREATE AN API SHCH THAT ADMIN CAN STORE TOTAL SCORE OF STUDENT.
	@PostMapping("/SavetotalPreScore")
	public ResponseEntity<ResponseStructure<?>> SavetotalPreScoreOfStudent(HttpServletRequest req,
			@RequestParam Integer pid) {

		return uservice.SavetotalPreScore(req, pid);
	}

	// CREATE AN API TO GET PRESENTATION OF STUDENT BASED OF ID OF PRESENTATION.
	@GetMapping("/getpresentation")
	public ResponseEntity<ResponseStructure<?>> fetchStudentPresentationbyId(@RequestParam Integer pid,
			HttpServletRequest req) {
		return uservice.fetchStudentPresentationbyId(pid, req);
	}

	// CREATE AN API SO THAT ADMIN CAN FETCH ALL THE PRESENTATION BASED ON UID OF
	// STUDENT.
	@GetMapping("/getAllpresentation")
	public ResponseEntity<ResponseStructure<?>> fetchAllPresentationbyStudentId(HttpServletRequest req,
			@RequestParam Integer uid) {
		return uservice.fetchAllPresentationbyStudentId(req, uid);
	}

	// CREATE AN API SUCH THAT ADMIN CAN RATE THE PRESENTATION BASED ON STUDENT ID
	// AND PRESENTATION ID.
	@PostMapping("/ratethePresentation")
	public ResponseEntity<ResponseStructure<?>> RatethePresentation(@RequestParam Integer uid,
			@RequestParam Integer pid, HttpServletRequest req, @RequestBody RatingDto rdto) {
		return uservice.RatethePresentation(uid, pid, req, rdto);
	}

	// CREATE AN API SUCH THAT ADMIN CAN ABLE TO GET ADMIN CAN GET RATING OF
	// PERTICULAR PRESENTATION.
	@GetMapping("/getRatingByPresentation")
	public ResponseEntity<ResponseStructure<?>> FetchRatingByPresentation(HttpServletRequest req,
			@RequestParam Integer pid) {
		return uservice.FetchRatingByPresentation(req, pid);
	}

	// CREATE AN API SUCH THAT ADMIN CAN ABLE TO GET OVERALL RATTING OF PERTICULAR
	// PRESENTATION OF STUDENT.
	@GetMapping("/OverallRatingByPid")
	public ResponseEntity<ResponseStructure<?>> findAverageTotalScoreByPresentationId(HttpServletRequest req,
			@RequestParam Integer pid) {
		return uservice.findAverageTotalScoreByPresentationId(req, pid);
	}

	// CRAETE AN API SUCH THAT ADMIN CNA GET AVERAGE RATING OF PERTICULAR STUDENT
	// PRESENTATION.
	@GetMapping("/studentRating")
	public ResponseEntity<ResponseStructure<?>> findAveragePresentationRatingOfStudent(HttpServletRequest req,
			@RequestParam Integer uid) {

		return uservice.findAveragePresentationRatingOfStudent(req, uid);
	}

}
