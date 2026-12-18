package com.ltm.training.producthive.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ltm.training.producthive.model.Transaction;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long>{

	/*
	 * Page :   A Page is a sublist of a list of objects.
	 * 			It allows you to retrieve a specific portion of the data,
	 *          along with information about the total number of pages,
	 *          the current page number, and the total number of elements.
	 *          
	 * Pageable :  Pageable is an interface that provides pagination & sorting information,
	 * 				such as the page number, page size, and sorting criteria.
	 * 				
	 */
	
	Page<Transaction> findByAccountNo(Long accountNo, Pageable pageable);
	
	Page<Transaction> findByTransactionType(String transactionType, Pageable pageable);
	
	Page<Transaction> findByAccountNoAndTransactionType(Long accountNo, String transactionType, Pageable pageable);
	
	Page<Transaction> findByCustomerNameContainingIgnoreCase(String name, Pageable pageable);
}


/**
* Author   :10879822
* Date     :4 Dec 2026
* Time     :2:35:39 pm
* Project  :product-restapi
*/