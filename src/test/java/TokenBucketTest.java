import com.project.RateLimiter.config.RateLimiterProperties;
import com.project.RateLimiter.model.RateLimiter;
import com.project.RateLimiter.model.TokenBucket;
import com.project.RateLimiter.model.TokenBucketResult;
import org.junit.jupiter.api.Test;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

public class TokenBucketTest {

    @Test
    void shouldAllowFirstRequest() {

        TokenBucket bucket = new TokenBucket(3, 0);

        TokenBucketResult result = bucket.allowRequest();

        assertTrue(result.isAllowed());
    }

    @Test
    void shouldBlockFourthRequest(){

        TokenBucket bucket = new TokenBucket(3,0);

        bucket.allowRequest();
        bucket.allowRequest();
        bucket.allowRequest();

        assertFalse(bucket.allowRequest().isAllowed());

    }

    @Test
    void shouldNotAllowMoreRequestsThanCapacityUnderConcurrentAccess() throws InterruptedException {

        TokenBucket bucket = new TokenBucket(10,0);

        ExecutorService executor =
                Executors.newFixedThreadPool(100);

        AtomicInteger success =
                new AtomicInteger();

        for(int i=0;i<100;i++) {
            executor.submit(() -> {

                if (bucket.allowRequest().isAllowed()) {

                    success.incrementAndGet();

                }

            });
        }

        executor.shutdown();

        assertTrue(executor.awaitTermination(5, TimeUnit.SECONDS));


        assertEquals(10, success.get());
    }

    @Test
    void shouldReturnRemainingTokens() {


        TokenBucket bucket = new TokenBucket(3, 0);


        TokenBucketResult result = bucket.allowRequest();


        assertEquals(2, result.getRemainingTokens());
    }

    @Test
    void shouldCreateDifferentBucketsForDifferentUsers() {


        RateLimiterProperties properties = new RateLimiterProperties();
        properties.setCapacity(3);
        properties.setRefillRate(0);

        RateLimiter rateLimiter = new RateLimiter(properties);


        rateLimiter.allowRequest("Alice");
        rateLimiter.allowRequest("Alice");
        rateLimiter.allowRequest("Alice");

        TokenBucketResult bobResult =
                rateLimiter.allowRequest("Bob");


        assertTrue(bobResult.isAllowed());
        assertEquals(2, bobResult.getRemainingTokens());
    }

    @Test
    void shouldReuseBucketForSameUser() {


        RateLimiterProperties properties = new RateLimiterProperties();
        properties.setCapacity(3);
        properties.setRefillRate(0);

        RateLimiter rateLimiter = new RateLimiter(properties);


        rateLimiter.allowRequest("Alice");
        rateLimiter.allowRequest("Alice");
        TokenBucketResult result =
                rateLimiter.allowRequest("Alice");


        assertEquals(0, result.getRemainingTokens());

        TokenBucketResult blocked =
                rateLimiter.allowRequest("Alice");

        assertFalse(blocked.isAllowed());
    }

    }


