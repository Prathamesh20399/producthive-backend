package com.ltm.training.producthive.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ltm.training.producthive.dto.DealerAndAddressProjection;
import com.ltm.training.producthive.exception.ResourceNotFoundException;
import com.ltm.training.producthive.model.Dealer;
import com.ltm.training.producthive.service.DealerService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:5173/") // Allow requests from React frontend
@RestController
@RequestMapping("/api")
public class DealerController {

	private final DealerService dealerService;

	public DealerController(DealerService dealerService) {
		super();
		this.dealerService = dealerService;
	}

	// http://localhost:8088/producthive/api/register-user
	@PostMapping("/register-user")
	public ResponseEntity<Dealer> registerDealer(@Valid @RequestBody Dealer dealer) {
		Dealer registeredDealer = dealerService.registerDealer(dealer);
		return ResponseEntity.status(HttpStatus.OK).body(registeredDealer);
	}

	/**
	 * http://localhost:8088/producthive/api/login-user Select body -> form-data and
	 * add two key-value pairs: email: <dealer_email> password: <dealer_password>
	 *
	 */
	@PostMapping("/login-user")
	public ResponseEntity<Boolean> loginUser(@RequestParam String email, @RequestParam String password) {
		return dealerService.loginUser(email, password);
	}

	/**
	 * GET http://localhost:8088/producthive/api/dealers/lname/{lname} e.g.
	 * http://localhost:8088/producthive/api/dealers/lname/Sharma
	 *
	 * Returns 200 with the Dealer, or 404 if no dealer has that last name.
	 */
	@GetMapping("/dealers/lname/{lname}")
	public ResponseEntity<Dealer> getDealerByLname(@PathVariable String lname) {
		Dealer dealer = dealerService.getDealerByLname(lname);
		return ResponseEntity.ok(dealer);
	}

	/**
	 * GET http://localhost:8088/producthive/api/dealers?lname=Sharma
	 *
	 * Returns 200 with a list of ALL dealers having that last name, or 404
	 * (ResourceNotFoundException) if none exist.
	 */
	@GetMapping("/dealers/by-last-name")
	public ResponseEntity<List<Dealer>> getDealersByLname(@RequestParam String lname) {
		List<Dealer> dealers = dealerService.getDealersByLname(lname);
		return ResponseEntity.ok(dealers);
	}

	/**
	 * GET
	 * http://localhost:8088/producthive/api/dealers/search?lname=Sharma&phoneNo=9876543210
	 *
	 * Returns 200 with the Dealer, or 404 if no dealer matches both values.
	 */
//	@GetMapping("/dealers/search")
//	public ResponseEntity<Dealer> getDealerByLnameAndPhoneNo(
//			@RequestParam String lname,
//			@RequestParam String phoneNo) {
//		Dealer dealer = dealerService.getDealerByLnameAndPhoneNo(lname, phoneNo);
//		return ResponseEntity.ok(dealer);
//	}

	// Search dealer using lname AND phoneNo
	@GetMapping("/dealers/by-last-name-and-phone")
	public ResponseEntity<List<Dealer>> searchDealer(@RequestParam String lname, @RequestParam String phoneNo) {
		System.out.println(lname + " " + phoneNo);

		List<Dealer> dealers = dealerService.searchDealer(lname, phoneNo);

		if (dealers.isEmpty()) {
			throw new ResourceNotFoundException("No Dealer found with lname: " + lname + " and phoneNo: " + phoneNo);
		}

		return ResponseEntity.ok(dealers);
	}
	
	Logger logger = LoggerFactory.getLogger(DealerController.class);
	
	//@CrossOrigin(origins = "http://localhost:5173/") // Allow requests from React frontend
	//http://localhost:8088/producthive/api/dealers/by-last-name
	@GetMapping("/dealers")
	public ResponseEntity<List<DealerAndAddressProjection>> getDealerInfo(){
		try {
			List<DealerAndAddressProjection> selectedFields=dealerService.getDealerInfo();
			logger.info("Dealer Information fetched Successfully");
			return ResponseEntity.ok(selectedFields);
		}catch(Exception e) {
			e.printStackTrace();
			logger.error("Dealer Information fetched UnSuccessfully");
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}
}
