package LLD_question.Rate_Limiter.mine;

public class AlertDecorator extends RateLimiterDecorator {

    public AlertDecorator(RateLimiter limiter) {
        super(limiter);
    }

    @Override
    public boolean handleRequest(String userId) {

        boolean allowed = wrappedRateLimiter.handleRequest(userId);

        if (!allowed) {
            System.out.println(
                    "ALERT: User exceeded limit: "
                            + userId
            );
        }

        return allowed;
    }
}
