package com.project.RateLimiter.service;

import com.project.RateLimiter.model.RateLimiter;
import com.project.RateLimiter.model.TokenBucketResult;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
@Component
public class RateLimiterService {

    public RateLimiterService(RateLimiter rateLimiter) {
        this.rateLimiter = rateLimiter;
    }

    private final RateLimiter rateLimiter;




    public TokenBucketResult allowRequest(String userId){

        return rateLimiter.allowRequest(userId);

    }

}
