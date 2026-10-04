package LLD_question.Rate_Limiter.mine.Strategy;

public interface RateLimitStrategy {
    boolean allowRequest(String userId);
}
