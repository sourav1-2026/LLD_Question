package LLD_question.Rate_Limiter.mine;

public interface RateLimiter {
    boolean handleRequest(String userId);
}
