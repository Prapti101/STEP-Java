import java.util.*;

class TokenBucket {
    int maxTokens;
    int tokens;
    long lastRefillTime;

    TokenBucket(int maxTokens) {
        this.maxTokens = maxTokens;
        this.tokens = maxTokens;
        this.lastRefillTime = System.currentTimeMillis();
    }

    synchronized boolean allowRequest() {
        refill();
        if (tokens > 0) {
            tokens--;
            return true;
        }
        return false;
    }

    void refill() {
        long now = System.currentTimeMillis();
        long elapsed = now - lastRefillTime;

        if (elapsed >= 3600000) {
            tokens = maxTokens;
            lastRefillTime = now;
        }
    }

    int getRemaining() {
        refill();
        return tokens;
    }

    long getResetTime() {
        return lastRefillTime + 3600000;
    }
}

class RateLimiter {

    private Map<String, TokenBucket> clients = new HashMap<>();
    private int limit = 1000;

    public synchronized String checkRateLimit(String clientId) {
        clients.putIfAbsent(clientId, new TokenBucket(limit));
        TokenBucket bucket = clients.get(clientId);

        if (bucket.allowRequest()) {
            return "Allowed (" + bucket.getRemaining() + " requests remaining)";
        } else {
            long retry = (bucket.getResetTime() - System.currentTimeMillis()) / 1000;
            return "Denied (0 requests remaining, retry after " + retry + "s)";
        }
    }

    public String getRateLimitStatus(String clientId) {
        TokenBucket bucket = clients.get(clientId);
        if (bucket == null) return "No data";

        int used = limit - bucket.getRemaining();
        return "{used: " + used + ", limit: " + limit + ", reset: " + bucket.getResetTime() + "}";
    }
}

public class Week1P6 {
    public static void main(String[] args) {

        RateLimiter limiter = new RateLimiter();

        System.out.println(limiter.checkRateLimit("abc123"));
        System.out.println(limiter.checkRateLimit("abc123"));
        System.out.println(limiter.getRateLimitStatus("abc123"));
    }
}