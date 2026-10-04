package LLD_question.Rate_Limiter.mine;

public class LoggingDecorator
        extends RateLimiterDecorator {

    public LoggingDecorator(RateLimiter limiter) {
        super(limiter);
    }

    @Override
    public boolean handleRequest(String userId) {

        boolean allowed = wrappedRateLimiter.handleRequest(userId);

        System.out.println(
                "User: " + userId +
                        " Allowed: " + allowed
        );

        return allowed;
    }
}
