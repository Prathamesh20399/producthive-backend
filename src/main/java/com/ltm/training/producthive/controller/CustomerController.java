package com.ltm.training.producthive.controller;


import java.io.IOException;
import java.util.List;

import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ltm.training.producthive.model.Customer;
import com.ltm.training.producthive.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

	private final CustomerService customerService;

	public CustomerController(CustomerService customerService) {
		super();
		this.customerService = customerService;
	}

	// Register customer with photograph and PDF documents
	// http://localhost:8088/producthive/api/customers/register
	@PostMapping(value = "/register", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<Customer> registerCustomer(@ModelAttribute Customer customer,
			@RequestParam("photo") MultipartFile photo, @RequestParam("aadhaar") MultipartFile aadhaar)
			throws IOException {

		Customer savedCustomer = customerService.registerCustomer(customer, photo, aadhaar);

		return ResponseEntity.status(HttpStatus.OK).body(savedCustomer);

	}

	// Get customer by ID
	// localhost:8088/producthive/api/customers/1
	@GetMapping("/{customerId}")
	public ResponseEntity<Customer> getCustomer(@PathVariable Long customerId) {
		return ResponseEntity.ok(customerService.getCustomerById(customerId));

	}

	// Get all customers
	@GetMapping
	public ResponseEntity<List<Customer>> getAllCustomers() {
		return ResponseEntity.ok(customerService.getAllCustomers());

	}

	// Download customer photograph
	// http://localhost:8088/producthive/api/customers/3/photo
	@GetMapping("/{customerId}/photo")
	public ResponseEntity<byte[]> downloadPhoto(@PathVariable Long customerId) {

		Customer customer = customerService.getCustomerById(customerId);
		return downloadFile(customer.getPhotoData(), customer.getPhotoName(), customer.getPhotoType());

	}

	// Download Aadhaar document
	// http://localhost:8088/producthive/api/customers/1/aadhaar
	@GetMapping("/{customerId}/aadhaar")
	public ResponseEntity<byte[]> downloadAadhaar(@PathVariable Long customerId) {

		Customer customer = customerService.getCustomerById(customerId);
		return downloadFile(customer.getAadhaarData(), customer.getAadhaarFileName(), customer.getAadhaarFileType());

	}

	// Common method for downloading files
	private ResponseEntity<byte[]> downloadFile(byte[] data, String fileName, String contentType) {

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.parseMediaType(contentType));
		headers.setContentDisposition(ContentDisposition.attachment().filename(fileName).build());

		return new ResponseEntity<>(data, headers, HttpStatus.OK);

	}

}


/**
* Author   :10879822
* Date     :18 Dec 2026
* Time     :11:50:37 am
* Project  :product-restapi
*/