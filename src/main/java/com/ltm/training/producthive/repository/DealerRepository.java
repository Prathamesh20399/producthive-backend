package com.ltm.training.producthive.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ltm.training.producthive.dto.DealerAndAddressProjection;
import com.ltm.training.producthive.model.Dealer;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;


@Repository
public interface DealerRepository extends JpaRepository<Dealer, Long> {

	/*
	 * Custom method to find dealer by email. (non id field)
	 * This method will be implemented by Spring Data JPA automatically based on the
	 * method name.
	 */
	
	Optional<Dealer> findByEmail(String email);
	
	/*
	 * Find dealer by last name. (unique match expected; Optional handles absence)
	 */
	Optional<Dealer> findByLname(String lname);

	/*
	 * Find ALL dealers sharing a last name.
	 * Returns an empty list (never null) when there are no matches.
	 * "findAllBy" and "findBy" are equivalent to Spring Data; "All" just reads better for lists.
	 */
	List<Dealer> findAllByLname(String lname);

	/*
	 * Find dealer by last name AND phone number.
	 * Parameter type must match the entity field type (Dealer.phoneNo is String).
	 */
	//Optional<Dealer> findByLnameAndPhoneNo(String lname, String phoneNo);
	
	List<Dealer> findByLnameAndPhoneNo(String lname, String phoneNo);
	
	@Query("""
			SELECT new com.ltm.training.producthive.dto.DealerAndAddressProjection(
        d.id, d.fname, d.lname, d.phoneNo, d.email, a.street, a.city, a.pincode
    )
    FROM Dealer d
    JOIN d.address a
			""")
	List<DealerAndAddressProjection> findSelectedFieldsFromDealerAndAddress();

	boolean existsByEmail(
			@Email(message = "Enter a valid email address") @NotBlank(message = "Email cannot be blank") String email);
}
