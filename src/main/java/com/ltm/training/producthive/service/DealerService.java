package com.ltm.training.producthive.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ltm.training.producthive.dto.DealerAndAddressProjection;
import com.ltm.training.producthive.exception.ResourceNotFoundException;
import com.ltm.training.producthive.model.Address;
import com.ltm.training.producthive.model.Dealer;
import com.ltm.training.producthive.repository.DealerRepository;

import jakarta.validation.Valid;

@Service
public class DealerService {

	private final DealerRepository dealerRepository;

	public DealerService(DealerRepository dealerRepository) {
		this.dealerRepository = dealerRepository;
	}

	@Transactional
	public Dealer registerDealer(@Valid Dealer dealer) {
		Address address = dealer.getAddress();
		if (address == null) {
			throw new IllegalArgumentException("Dealer address is required");
		}

		// Maintain both sides of the bidirectional 1-to-1 relationship.
		dealer.setAddress(address);
		address.setDealer(dealer);

		// CascadeType.ALL on Dealer.address saves the Address with the Dealer.
		return dealerRepository.save(dealer);
	}
	
	public ResponseEntity<Boolean> loginUser(String email, String password) {
		Dealer dealer = dealerRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("Dealer not found with email: " + email));
 
		if (!dealer.getPassword().equals(password)) {
			return ResponseEntity.ok(false);
		}
 
		return ResponseEntity.ok(true);
	}

	/**
	 * Fetch a dealer by last name.
	 *
	 * @throws ResourceNotFoundException (HTTP 404) when no dealer matches.
	 */
	@Transactional(readOnly = true)
	public Dealer getDealerByLname(String lname) {
		return dealerRepository.findByLname(lname)
				.orElseThrow(() -> new ResourceNotFoundException(
						"Dealer not found with last name: " + lname));
	}

	/**
	 * Fetch ALL dealers sharing a last name.
	 *
	 * @return non-empty list of matching dealers
	 * @throws ResourceNotFoundException (HTTP 404) when the list is empty.
	 */
	@Transactional(readOnly = true)
	public List<Dealer> getDealersByLname(String lname) {
		List<Dealer> dealers = dealerRepository.findAllByLname(lname);
		if (dealers.isEmpty()) {
			throw new ResourceNotFoundException("No dealers found with last name: " + lname);
		}
		return dealers;
	}

	/**
	 * Fetch a dealer by last name and phone number.
	 *
	 * @throws ResourceNotFoundException (HTTP 404) when no dealer matches.
	 */
//	@Transactional(readOnly = true)
//	public Dealer getDealerByLnameAndPhoneNo(String lname, String phoneNo) {
//		return dealerRepository.findByLnameAndPhoneNo(lname, phoneNo)
//				.orElseThrow(() -> new ResourceNotFoundException(
//						"Dealer not found with last name: " + lname + " and phone no: " + phoneNo));
//	}
	
	// Search using both lname AND phoneNo
    public List<Dealer> searchDealer(String lname, String phoneNo) {
 
        return dealerRepository.findByLnameAndPhoneNo(lname, phoneNo);
    }

    public List<DealerAndAddressProjection> getDealerInfo() {
        return dealerRepository.findSelectedFieldsFromDealerAndAddress(); //Invokes Custom Query method
    }
}