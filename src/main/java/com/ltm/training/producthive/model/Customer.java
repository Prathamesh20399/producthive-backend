package com.ltm.training.producthive.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "Customers")
@Getter
@Setter
public class Customer {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long customerId;

	private String customerName;
	private String email;
	private String phoneNo;
	private String accountType;

	// Customer photograph
	private String photoName;
	private String photoType;
	
	//Lob for storing large binary data (e.g., images, documents)
	@Lob
	@Column(columnDefinition = "LONGBLOB")
	private byte[] photoData;

	// Aadhaar PDF document
	private String aadhaarFileName;
	private String aadhaarFileType;

	@Lob
	@Column(columnDefinition = "LONGBLOB")
	private byte[] aadhaarData;
}



/**
* Author   :10879822
* Date     :18 Dec 2026
* Time     :11:51:05 am
* Project  :product-restapi
*/