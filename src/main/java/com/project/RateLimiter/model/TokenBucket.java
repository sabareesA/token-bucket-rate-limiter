package com.project.RateLimiter.model;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class TokenBucket {

    public TokenBucket(int capacity, int refillRate) {
        this.capacity = capacity;
        this.refillRate = refillRate;
        this.availableTokens = capacity;
        this.lastRefillTimestamp = System.currentTimeMillis();
    }

    private final int capacity;

    private int availableTokens;

    private final int refillRate;

    private long lastRefillTimestamp;

    private static final Logger log =
            LoggerFactory.getLogger(TokenBucket.class);


    private void refillToken() {

        long currentTime = System.currentTimeMillis();

        long elapsedTime = currentTime - lastRefillTimestamp;

        long seconds = elapsedTime / 1000;

        long tokensToAdd = seconds * refillRate;

        if (tokensToAdd > 0) {

            availableTokens = Math.min(
                    capacity,
                    availableTokens + (int) tokensToAdd
            );

            lastRefillTimestamp += seconds * 1000;
        }

    }

    public synchronized TokenBucketResult allowRequest() {

        refillToken();


        if(availableTokens > 0)
        {
            availableTokens--;
            log.info("Available Tokens: {}",availableTokens);
           return new TokenBucketResult(true,availableTokens);
        }

        log.warn("Bucket Limit Exceeded!!!");
        return new TokenBucketResult(false,availableTokens);


    }



}
