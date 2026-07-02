package com.project.RateLimiter.model;


import com.project.RateLimiter.config.RateLimiterProperties;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.concurrent.ConcurrentHashMap;


@Component
public class RateLimiter {

    public RateLimiter(RateLimiterProperties rateLimiterProperties) {
        this.rateLimiterProperties = rateLimiterProperties;
    }

    private final RateLimiterProperties rateLimiterProperties;


    private final ConcurrentHashMap<String, TokenBucket> buckets =
            new ConcurrentHashMap<>();


    public TokenBucketResult allowRequest(String userId) {

        TokenBucket bucket = buckets.computeIfAbsent(userId, id -> new TokenBucket(rateLimiterProperties.getCapacity(), rateLimiterProperties.getRefillRate()));

        return bucket.allowRequest();

    }
}
