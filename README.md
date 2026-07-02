# Token Bucket Rate Limiter

A production-style Token Bucket Rate Limiter built using Spring Boot.

---

## 📌 Features

- Token Bucket Algorithm
- Thread-safe implementation
- Configurable capacity and refill rate
- Spring MVC Interceptor
- Swagger/OpenAPI Documentation
- SLF4J Logging
- Unit Testing with JUnit 5
- Concurrency Testing using ExecutorService

---

## 🛠 Tech Stack

- Java 25
- Spring Boot
- Maven
- JUnit 5
- Swagger (springdoc-openapi)
- SLF4J

---

## 📂 Project Structure

```
Controller
     │
     ▼
Interceptor
     │
     ▼
Service
     │
     ▼
RateLimiter
     │
     ▼
TokenBucket
```

---

## ⚙️ Configuration

Configure the bucket in `application.properties`:

```properties
ratelimiter.capacity=10
ratelimiter.refill-rate=1
```

---

## 📡 API

### GET

```
/api/test?userId=Alice
```

Success Response

```json
{
  "allowed": true,
  "message": "Request Allowed",
  "remainingTokens": 9
}
```

Blocked Response

```json
{
  "allowed": false,
  "message": "Too Many Requests",
  "remainingTokens": 0
}
```

---

## 📖 Swagger

After starting the application:

```
http://localhost:8081/swagger-ui/index.html
```

---

## ✅ Tests

- shouldAllowFirstRequest
- shouldBlockFourthRequest
- shouldReturnRemainingTokens
- shouldCreateDifferentBucketsForDifferentUsers
- shouldReuseBucketForSameUser
- shouldNotAllowMoreRequestsThanCapacityUnderConcurrentAccess

---

##  Concepts Learned

- Thread Safety
- Race Conditions
- ConcurrentHashMap
- AtomicInteger
- ExecutorService
- Spring Interceptors
- DTO Design
- ResponseEntity
- Configuration Properties
- Swagger/OpenAPI