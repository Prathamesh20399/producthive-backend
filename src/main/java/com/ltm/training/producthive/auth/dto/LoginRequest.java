package com.ltm.training.producthive.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(@Email
        @NotBlank
        String email,
 
        @NotBlank
        String password) {

}


/**
* Author   :10879822
* Date     :8 Dec 2026
* Time     :4:03:30 pm
* Project  :product-restapi
*/