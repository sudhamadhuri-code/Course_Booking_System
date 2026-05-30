package com.cbs.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.cbs.dto.CreateOfferingRequest;
import com.cbs.dto.OfferingWithSessionsResponse;
import com.cbs.entity.Offering;
import com.cbs.service.OfferingService;

@RestController
@RequestMapping("/offerings")
public class OfferingController {

	@Autowired
	private OfferingService offeringService;

	@PostMapping
	public Offering createOffering(@RequestBody CreateOfferingRequest request) {
		return offeringService.createOffering(request);
	}


	@GetMapping
	public List<OfferingWithSessionsResponse> getOfferings() {

		return offeringService.getAllOfferings();
		
		
	}
}