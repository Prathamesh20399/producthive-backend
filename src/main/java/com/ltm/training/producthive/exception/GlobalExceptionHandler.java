package com.ltm.training.producthive.exception;

import java.time.Instant;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
* Author   :10879822
* Date     :3 Dec 2026
* Time     :3:21:10 pm
* Project  :product-restapi
*/

/**
* GlobalExceptionHandler is a centralized exception handling component in a
* Spring Boot application.
*
* This approach allows you to remove exception handling logic from
* individual controllers and keep it in one place,
*
* @RestControllerAdvice annotation is a specialized version of @ControllerAdvice
* that combines @ControllerAdvice and @ResponseBody.
*
* It makes this class a global exception handler that can handle exceptions
* thrown by any controller in the application.
*/

@RestControllerAdvice
public class GlobalExceptionHandler {

	// @ExceptionHandler annotation is used to define a method that will handle
	// a specific type of exception.
	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<Map<String, Object>> handleProductNotFound(ProductNotFoundException ex) {
		Map<String, Object> body = Map.of("timestamp", Instant.now().toString(), "status", HttpStatus.NOT_FOUND.value(),
				"error", HttpStatus.NOT_FOUND.getReasonPhrase(), "message", ex.getMessage());

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
	}
}


