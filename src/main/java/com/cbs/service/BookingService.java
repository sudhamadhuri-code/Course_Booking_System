package com.cbs.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cbs.dto.ApiResponse;
import com.cbs.dto.BookingRequest;
import com.cbs.entity.Booking;
import com.cbs.entity.BookingSession;
import com.cbs.entity.Session;
import com.cbs.repo.BookingRepository;
import com.cbs.repo.BookingSessionRepository;
import com.cbs.repo.SessionRepository;

import jakarta.transaction.Transactional;

@Service
public class BookingService {

	@Autowired
	private BookingRepository bookingRepository;
	@Autowired
	private BookingSessionRepository bookingSessionRepository;
	@Autowired
	private SessionRepository sessionRepository;

	@Transactional
	public ApiResponse<Booking> bookOffering(BookingRequest request) {

		bookingRepository.lockParentBookings(request.getParentId());

		long conflicts = bookingSessionRepository.countConflicts(request.getParentId(), request.getOfferingId());

		if (conflicts > 0) {

			ApiResponse<Booking> apiResponse = new ApiResponse<Booking>();
			apiResponse.setSuccess(false);
			apiResponse.setMessage("Booking failed because session timings overlap with your existing bookings.");
			return apiResponse;
		}

		Booking booking = new Booking();
		booking.setParentId(request.getParentId());
		booking.setOfferingId(request.getOfferingId());
		booking.setStatus("BOOKED");

		booking = bookingRepository.save(booking);

		List<Session> sessions = sessionRepository.findByOfferingId(request.getOfferingId());

		for (Session session : sessions) {

			BookingSession bookingSession = new BookingSession();
			bookingSession.setBookingId(booking.getId());
			bookingSession.setParentId(request.getParentId());
			bookingSession.setSessionId(session.getId());
			bookingSession.setStartTimeUtc(session.getStartTimeUtc());
			bookingSession.setEndTimeUtc(session.getEndTimeUtc());

			bookingSessionRepository.save(bookingSession);
		}

		ApiResponse<Booking> apiResponse = new ApiResponse<Booking>();
		apiResponse.setSuccess(true);
		apiResponse.setMessage("Offering booked successfully.");
		apiResponse.setData(booking);

		return apiResponse;
	}

	public List<Booking> getBookings(Long parentId) {
		return bookingRepository.findByParentId(parentId);
	}

}
