package LLD_question.Rate_Limiter.mine;

import LLD_question.Rate_Limiter.mine.Factory.RateLimiterFactory;
import LLD_question.Rate_Limiter.mine.model.User;


public class RateLimiterService  {

    public boolean processRequest(User user) {

        RateLimiter limiter = RateLimiterFactory.getLimiter(user.getTierType());

        if (limiter == null) {
            throw new RuntimeException("No limiter configured");
        }

        return limiter.handleRequest(user.getUserId());
    }
}
