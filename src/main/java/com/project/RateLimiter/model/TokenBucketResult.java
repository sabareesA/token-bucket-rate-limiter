package com.project.RateLimiter.model;

public class TokenBucketResult {

    public TokenBucketResult(boolean allowed, int remainingTokens) {
        this.allowed = allowed;
        this.remainingTokens = remainingTokens;
    }

    private final boolean allowed;

    private final int remainingTokens;

    public boolean isAllowed() {
        return allowed;
    }

    public int getRemainingTokens() {
        return remainingTokens;
    }
}
