package com.cbs.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cbs.dto.AddSessionRequest;
import com.cbs.dto.SessionResponse;
import com.cbs.service.SessionService;

@RestController
@RequestMapping("/offerings")
public class SessionController {

	@Autowired
	private SessionService sessionService;

	@PostMapping("/{offeringId}/addSessions")
	public String addSessions(@PathVariable Long offeringId, @RequestBody AddSessionRequest request) {

		sessionService.addSessions(offeringId, request);

		return "Sessions Added Successfully";
	}

	@GetMapping("/{offeringId}/sessions")
	public List<SessionResponse> getSessions(@PathVariable Long offeringId) {

		return sessionService.getSessionsByOffering(offeringId);
	}
}