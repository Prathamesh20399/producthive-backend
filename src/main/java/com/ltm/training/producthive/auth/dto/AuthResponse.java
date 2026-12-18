package com.ltm.training.producthive.auth.dto;

public record AuthResponse(String token,
        String tokenType,
        long expiresIn) {

}


/**
* Author   :10879822
* Date     :8 Dec 2026
* Time     :4:04:35 pm
* Project  :product-restapi
*/