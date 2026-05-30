package com.cbs.entity;

import java.time.Instant;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "sessions")
public class Session {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private Long offeringId;

	private Long teacherId;

	private Instant startTimeUtc;

	private Instant endTimeUtc;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getOfferingId() {
		return offeringId;
	}

	public void setOfferingId(Long offeringId) {
		this.offeringId = offeringId;
	}

	public Long getTeacherId() {
		return teacherId;
	}

	public void setTeacherId(Long teacherId) {
		this.teacherId = teacherId;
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
