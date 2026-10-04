package LLD_question.Rate_Limiter.mine;

public abstract class RateLimiterDecorator implements RateLimiter {

    protected RateLimiter wrappedRateLimiter;

    public  RateLimiterDecorator(RateLimiter wrappedRateLimiter) {
        this.wrappedRateLimiter = wrappedRateLimiter;
    }
}
