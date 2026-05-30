package com.cbs.entity;

import java.time.Instant;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "booking_sessions")
public class BookingSession {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private Long bookingId;

	private Long parentId;

	private Long sessionId;

	private Instant startTimeUtc;

	private Instant endTimeUtc;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getBookingId() {
		return bookingId;
	}

	public void setBookingId(Long bookingId) {
		this.bookingId = bookingId;
	}

	public Long getParentId() {
		return parentId;
	}

	public void setParentId(Long parentId) {
		this.parentId = parentId;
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
