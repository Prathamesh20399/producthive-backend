package com.ltm.training.producthive.security;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

@Service
public class JwtBlackListService {

	private final Set<String> blacklistedTokens = ConcurrentHashMap.newKeySet();

	public void blacklistToken(String token) {
		blacklistedTokens.add(token);
	}

	public boolean isBlacklisted(String token) {
		return blacklistedTokens.contains(token);
	}
}

/**
* Author   :10879822
* Date     :18 Dec 2026
* Time     :12:03:10 pm
* Project  :product-restapi
*/