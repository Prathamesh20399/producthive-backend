package com.ltm.training.producthive.security;

import org.springframework.security.core.userdetails.User;

/**
* Author   :10879822
* Date     :8 Dec 2026
* Time     :4:31:03 pm
* Project  :product-restapi
* 
* Spring Security needs a way to load a registered dealer
 * from MySQL when authenticating a request.
 *
 * Here, ROLE_DEALER is assigned to every authenticated dealer.
 * There is no Admin role or separate Admin entity.
 * This implementation assumes your Dealer entity has getEmail() and getPassword() methods.
*/

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ltm.training.producthive.model.Dealer;
import com.ltm.training.producthive.repository.DealerRepository;

@Service
public class DealerUserDetailsService implements UserDetailsService{

	private final DealerRepository dealerRepository;
	
	
	public DealerUserDetailsService(DealerRepository dealerRepository) {
		super();
		this.dealerRepository = dealerRepository;
	}


	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		Dealer dealer = dealerRepository.findByEmail(email)
                .orElseThrow(() ->
                    new UsernameNotFoundException(
                        "Dealer not found: " + email));

        return User.withUsername(dealer.getEmail())
                .password(dealer.getPassword())
                .authorities("ROLE_DEALER")
                .build();
	}

}


