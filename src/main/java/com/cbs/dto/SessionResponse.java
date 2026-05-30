package com.cbs.dto;

import java.time.Instant;

public class SessionResponse {

	private Long sessionId;

	private Instant startTimeUtc;

	private Instant endTimeUtc;

	public SessionResponse() {
	}

	public SessionResponse(Long sessionId, Instant startTimeUtc, Instant endTimeUtc) {
		this.sessionId = sessionId;
		this.startTimeUtc = startTimeUtc;
		this.endTimeUtc = endTimeUtc;
	}

	public Long getSessionId() {
		return sessionId;
	}

	public void setSessionId(Long sessionId) {
		this.sessionId = sessionId;
	}

	public Instant getStartTimeUtc() {
		return startTimeUtc;
	}

	public void setStartTimeUtc(Instant startTimeUtc) {
		this.startTimeUtc = startTimeUtc;
	}

	public Instant getEndTimeUtc() {
		return endTimeUtc;
	}

	public void setEndTimeUtc(Instant endTimeUtc) {
		this.endTimeUtc = endTimeUtc;
	}
}