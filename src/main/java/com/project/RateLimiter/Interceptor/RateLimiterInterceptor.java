package com.project.RateLimiter.Interceptor;

import com.project.RateLimiter.model.TokenBucketResult;
import com.project.RateLimiter.service.RateLimiterService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class RateLimiterInterceptor implements HandlerInterceptor {

    private final RateLimiterService rateLimiterService;

    public RateLimiterInterceptor(RateLimiterService rateLimiterService) {
        this.rateLimiterService = rateLimiterService;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        String userId = request.getParameter("userId");

        if (userId == null || userId.isBlank()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.setContentType("application/json");

            response.getWriter().write("""
    {
        "message": "userId is required"
    }
    """);

            return false;
        }

        TokenBucketResult result =
                rateLimiterService.allowRequest(userId);

        if (result.isAllowed()) {
            request.setAttribute("rateLimiterResult", result);
            return true;
        }

        response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
        response.setContentType("application/json");

        response.getWriter().write("""
{
    "allowed": false,
    "message": "Too Many Requests",
    "remainingTokens": 0
}
""");
        return false;
    }


}
