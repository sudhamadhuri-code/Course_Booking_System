package com.cbs.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.cbs.entity.BookingSession;

public interface BookingSessionRepository extends JpaRepository<BookingSession, Long> {
	@Query(value = """
			SELECT COUNT(*)
			FROM booking_sessions bs
			JOIN sessions s
			ON s.offering_id = :offeringId
			WHERE bs.parent_id = :parentId
			AND bs.start_time_utc < s.end_time_utc
			AND bs.end_time_utc > s.start_time_utc
			""", nativeQuery = true)
	long countConflicts(Long parentId, Long offeringId);
}
