package com.kiosk.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.kiosk.config.AuthTokenCache;
import com.kiosk.dto.AuthResponse;
import com.kiosk.dto.LoginDto;

import reactor.core.publisher.Mono;

@Service
public class AuthService {

    private final WebClient webClient;
    private final AuthTokenCache tokenCache;

    public AuthService(WebClient webClient, AuthTokenCache tokenCache) {
        this.webClient = webClient;
        this.tokenCache = tokenCache;
    }

    public Mono<String> getValidToken() {
    	String cached = tokenCache.getToken();
    	if (cached != null) {
    		return Mono.just(cached);
    	}

    	return webClient.post()
    			.uri("http://localhost:8080/v1/resident/login")
    			.bodyValue(new LoginDto("john.doe", "Pass@123"))
    			.retrieve()
    			.bodyToMono(AuthResponse.class)
    			.doOnNext(res ->
    			tokenCache.setToken(res.getToken(), res.getExpiryTime().toEpochMilli())
    					)
    			.map(AuthResponse::getToken);
    }
}

