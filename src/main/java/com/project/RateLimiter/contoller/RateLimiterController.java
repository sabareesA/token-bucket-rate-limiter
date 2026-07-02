package com.project.RateLimiter.contoller;

import com.project.RateLimiter.dto.RateLimiterResponse;
import com.project.RateLimiter.model.TokenBucketResult;
import com.project.RateLimiter.service.RateLimiterService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api")
@Tag(name = "Rate Limiter API", description = "Token Bucket Rate Limiter Endpoints")
public class RateLimiterController {



    @Operation(
            summary = "Test Rate Limiter",
            description = "Checks whether the user is allowed based on the Token Bucket algorithm."
    )
    @GetMapping("/test")
    public ResponseEntity<RateLimiterResponse> test(@Parameter(
            description = "Unique user ID",
            example = "Alice"
    ) @RequestParam String userId,HttpServletRequest request) {

        TokenBucketResult result =
                (TokenBucketResult) request.getAttribute("rateLimiterResult");

        RateLimiterResponse response =
                new RateLimiterResponse(
                        result.isAllowed(),
                        "Request Allowed",
                        result.getRemainingTokens()
                );

        return ResponseEntity.ok(response);
    }
}

