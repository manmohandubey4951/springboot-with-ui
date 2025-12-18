package com.kiosk.config;

import java.time.Instant;

import org.springframework.stereotype.Component;

@Component
public class AuthTokenCache {

    private volatile String token;
    private volatile Instant expiryTime;

    public synchronized String getToken() {
        if (token == null || Instant.now().isAfter(expiryTime)) {
            token = null;
        }
        return token;
    }

    public synchronized void setToken(String token, long expiresInSeconds) {
        this.token = token;
        this.expiryTime = Instant.now().plusSeconds(expiresInSeconds - 30);
    }
}

