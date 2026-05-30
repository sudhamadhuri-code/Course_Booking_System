package com.cbs.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cbs.dto.ApiResponse;
import com.cbs.dto.BookingRequest;
import com.cbs.entity.Booking;
import com.cbs.service.BookingService;

@RestController
@RequestMapping("/parent")
public class ParentController {

	@Autowired
	private BookingService bookingService;

	@PostMapping("/bookings")
	public ResponseEntity<ApiResponse<Booking>> bookOffering(@RequestBody BookingRequest request) {

		ApiResponse<Booking> response = bookingService.bookOffering(request);

		if (!response.isSuccess()) {

			return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
		}

		return ResponseEntity.ok(response);
	}

	@GetMapping("/{parentId}/bookings")
	public List<Booking> getBookings(@PathVariable Long parentId) {
		return bookingService.getBookings(parentId);
	}
}