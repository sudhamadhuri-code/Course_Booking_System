package com.cbs.service;


import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cbs.dto.CreateOfferingRequest;
import com.cbs.dto.OfferingWithSessionsResponse;
import com.cbs.dto.SessionResponse;
import com.cbs.entity.Course;
import com.cbs.entity.Offering;
import com.cbs.entity.Session;
import com.cbs.entity.Teacher;
import com.cbs.repo.CourseRepository;
import com.cbs.repo.OfferingRepository;
import com.cbs.repo.SessionRepository;
import com.cbs.repo.TeacherRepository;

@Service
public class OfferingService {

	@Autowired
	private OfferingRepository offeringRepository;

	@Autowired
	private SessionRepository sessionRepository;

	@Autowired
	private TeacherRepository teacherRepository;
	
	@Autowired
	private CourseRepository courseRepository;
	
	
	
	

	public Offering createOffering(CreateOfferingRequest request) {

		Teacher teacher = teacherRepository.findById(request.getTeacherId())
				.orElseThrow(() -> new RuntimeException("Teacher not found with id : " + request.getTeacherId()));

		Course course = courseRepository.findById(request.getCourseId())
				.orElseThrow(() -> new RuntimeException("Course not found with id : " + request.getCourseId()));

		Offering offering = new Offering();

		offering.setCourseId(course.getId());
		offering.setTeacherId(teacher.getId());
		offering.setTitle(request.getTitle());
		offering.setTeacherTimezone(teacher.getTimezone());

		return offeringRepository.save(offering);
	}

	public List<OfferingWithSessionsResponse> getTeacherOfferings(Long teacherId) {

		List<Offering> offerings = offeringRepository.findByTeacherId(teacherId);

		List<OfferingWithSessionsResponse> response = new ArrayList<>();

		for (Offering offering : offerings) {

			List<Session> sessions = sessionRepository.findByOfferingId(offering.getId());

			List<SessionResponse> sessionResponses = new ArrayList<>();

			for (Session session : sessions) {

				SessionResponse sessionResponse = new SessionResponse();

				sessionResponse.setSessionId(session.getId());

				sessionResponse.setStartTimeUtc(session.getStartTimeUtc());

				sessionResponse.setEndTimeUtc(session.getEndTimeUtc());

				sessionResponses.add(sessionResponse);
			}

			OfferingWithSessionsResponse offeringResponse = new OfferingWithSessionsResponse();

			offeringResponse.setOfferingId(offering.getId());

			offeringResponse.setTitle(offering.getTitle());

			offeringResponse.setTeacherId(offering.getTeacherId());

			offeringResponse.setSessions(sessionResponses);

			response.add(offeringResponse);
		}

		return response;
	}

	public List<OfferingWithSessionsResponse> getAllOfferings() {

		List<Offering> offerings = offeringRepository.findAll();

		List<OfferingWithSessionsResponse> response = new ArrayList<>();

		for (Offering offering : offerings) {

			List<Session> sessions = sessionRepository.findByOfferingId(offering.getId());

			List<SessionResponse> sessionResponses = new ArrayList<>();

			for (Session session : sessions) {

				SessionResponse sessionResponse = new SessionResponse();

				sessionResponse.setSessionId(session.getId());

				sessionResponse.setStartTimeUtc(session.getStartTimeUtc());

				sessionResponse.setEndTimeUtc(session.getEndTimeUtc());

				sessionResponses.add(sessionResponse);
			}

			OfferingWithSessionsResponse offeringResponse = new OfferingWithSessionsResponse();

			offeringResponse.setOfferingId(offering.getId());

			offeringResponse.setTitle(offering.getTitle());

			offeringResponse.setTeacherId(offering.getTeacherId());

			offeringResponse.setSessions(sessionResponses);

			response.add(offeringResponse);
		}

		return response;
	}
}
