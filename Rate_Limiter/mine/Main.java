package LLD_question.Rate_Limiter.mine;

import LLD_question.Rate_Limiter.mine.Enum.TierType;
import LLD_question.Rate_Limiter.mine.Factory.RateLimiterFactory;
import LLD_question.Rate_Limiter.mine.Strategy.FixedWindowStrategy;
import LLD_question.Rate_Limiter.mine.Strategy.RateLimitStrategy;
import LLD_question.Rate_Limiter.mine.model.RateLimiterConfig;
import LLD_question.Rate_Limiter.mine.model.User;

public class Main {



    public static void main(String[] args) throws InterruptedException {

        RateLimiterConfig freeConfig = new RateLimiterConfig.Builder().setMaxRequests(3).setWindowSizeInMillis(5000).setLoggingEnabled(true).setAlertEnabled(true).build();

        RateLimitStrategy freeStrategy = new FixedWindowStrategy(freeConfig);

        RateLimiterFactory.registerTier(TierType.FREE, freeConfig, freeStrategy);

        User user = new User("U1", TierType.FREE);

        RateLimiterService service = new RateLimiterService();

        for (int i = 1; i <= 5; i++) {

            boolean allowed = service.processRequest(user);

            System.out.println("Request " + i + " -> " + allowed);

            Thread.sleep(1000);
        }
    }
}
