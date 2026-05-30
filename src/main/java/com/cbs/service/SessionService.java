package com.cbs.service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.cbs.dto.AddSessionRequest;
import com.cbs.dto.SessionData;
import com.cbs.dto.SessionResponse;
import com.cbs.entity.Offering;
import com.cbs.entity.Session;
import com.cbs.repo.OfferingRepository;
import com.cbs.repo.SessionRepository;
import com.cbs.util.TimeUtil;

@Service
public class SessionService {

	private final SessionRepository sessionRepository;
	private final OfferingRepository offeringRepository;

	public SessionService(SessionRepository sessionRepository, OfferingRepository offeringRepository) {

		this.sessionRepository = sessionRepository;
		this.offeringRepository = offeringRepository;
	}

	public void addSessions(Long offeringId, AddSessionRequest request) {

		Offering offering = offeringRepository.findById(offeringId)
				.orElseThrow(() -> new RuntimeException("Offering not found with id : " + offeringId));

		if (request.getSessions() == null || request.getSessions().isEmpty()) {
			throw new RuntimeException("Sessions list cannot be empty");
		}

		List<Session> sessionsToSave = new ArrayList<>();

		for (SessionData s : request.getSessions()) {

			Instant startUtc = TimeUtil.convertToUtc(s.getStartTime(), offering.getTeacherTimezone());

			Instant endUtc = TimeUtil.convertToUtc(s.getEndTime(), offering.getTeacherTimezone());

			if (endUtc.isBefore(startUtc)) {
				throw new RuntimeException("End time cannot be before start time");
			}

			Session session = new Session();

			session.setOfferingId(offeringId);
			session.setTeacherId(offering.getTeacherId());
			session.setStartTimeUtc(startUtc);
			session.setEndTimeUtc(endUtc);

			sessionsToSave.add(session);
		}

		sessionRepository.saveAll(sessionsToSave);
	}

	public List<SessionResponse> getSessionsByOffering(Long offeringId) {

		List<Session> sessions = sessionRepository.findByOfferingId(offeringId);

		List<SessionResponse> responseList = new ArrayList<>();

		for (Session session : sessions) {

			SessionResponse response = new SessionResponse();

			response.setSessionId(session.getId());
			response.setStartTimeUtc(session.getStartTimeUtc());
			response.setEndTimeUtc(session.getEndTimeUtc());

			responseList.add(response);
		}

		return responseList;
	}
}