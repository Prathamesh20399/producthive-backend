package com.ltm.training.producthive.security;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.jwt")
public record JwtProperties(String secret,
		long expirationMs) {

}


/**
* Author   :10879822
* Date     :8 Dec 2026
* Time     :3:11:07 pm
* Project  :product-restapi
*/