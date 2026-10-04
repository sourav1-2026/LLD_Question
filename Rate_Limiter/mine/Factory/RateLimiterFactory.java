package LLD_question.Rate_Limiter.mine.Factory;

import LLD_question.Rate_Limiter.mine.AlertDecorator;
import LLD_question.Rate_Limiter.mine.DefaultRateLimiter;
import LLD_question.Rate_Limiter.mine.Enum.TierType;
import LLD_question.Rate_Limiter.mine.LoggingDecorator;
import LLD_question.Rate_Limiter.mine.RateLimiter;
import LLD_question.Rate_Limiter.mine.Strategy.RateLimitStrategy;
import LLD_question.Rate_Limiter.mine.model.RateLimiterConfig;

import java.util.concurrent.ConcurrentHashMap;

public class RateLimiterFactory {

    private static final ConcurrentHashMap<TierType, RateLimiter> limiterMap = new ConcurrentHashMap<>();

    private static final ConcurrentHashMap<TierType, RateLimiterConfig> configMap = new ConcurrentHashMap<>();

    public static synchronized void registerTier(TierType tier, RateLimiterConfig config, RateLimitStrategy strategy) {

        if (limiterMap.containsKey(tier)) {
            return;
        }

        RateLimiter limiter = new DefaultRateLimiter(strategy);

        if (config.isLoggingEnabled()) {
            limiter = new LoggingDecorator(limiter);
        }

        if (config.isAlertEnabled()) {
            limiter = new AlertDecorator(limiter);
        }

        limiterMap.put(tier, limiter);
        configMap.put(tier, config);
    }

    public static RateLimiter getLimiter(TierType tier) {
        return limiterMap.get(tier);
    }
}
