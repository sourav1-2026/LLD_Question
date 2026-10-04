package LLD_question.Rate_Limiter.mine;

import LLD_question.Rate_Limiter.mine.Strategy.RateLimitStrategy;

public class DefaultRateLimiter implements  RateLimiter{
    private RateLimitStrategy strategy;

    public DefaultRateLimiter(RateLimitStrategy strategy) {
        this.strategy=strategy;
    }


    @Override
    public boolean handleRequest(String userId) {
        return  strategy.allowRequest(userId);
    }

    public void updateStrategy(RateLimitStrategy strategy) {
        this.strategy = strategy;
    }
}
