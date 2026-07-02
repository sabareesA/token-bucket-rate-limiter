package com.project.RateLimiter.dto;

public class RateLimiterResponse {

    private final boolean allowed;
    private final String message;
    private final int remainingTokens;

    public RateLimiterResponse(boolean allowed, String message, int remainingTokens) {
        this.allowed = allowed;
        this.message = message;
        this.remainingTokens = remainingTokens;
    }

    public boolean isAllowed() {
        return allowed;
    }

    public String getMessage() {
        return message;
    }

    public int getRemainingTokens() {
        return remainingTokens;
    }
}
