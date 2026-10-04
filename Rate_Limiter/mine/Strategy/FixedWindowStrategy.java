package LLD_question.Rate_Limiter.mine.Strategy;

import LLD_question.Rate_Limiter.mine.model.RateLimiterConfig;
import LLD_question.Rate_Limiter.mine.model.RequestInfo;

import java.util.concurrent.ConcurrentHashMap;

public class FixedWindowStrategy implements RateLimitStrategy{

    private final RateLimiterConfig config;

    private final ConcurrentHashMap<String, RequestInfo> requestMap=new ConcurrentHashMap<>();

    public FixedWindowStrategy(RateLimiterConfig config) {
        this.config = config;
    }

    @Override
    public boolean allowRequest(String userId) {

        long currentTime =System.currentTimeMillis();

        RequestInfo info=requestMap.get(userId);

        if(info==null){
            requestMap.put(userId,new RequestInfo(1,currentTime));
            return true;
        }

        long timepassed=currentTime-info.getLastRequestTime();

        if(timepassed>config.getWindowSizeInMillis()){
            info.reset(currentTime);
            return true;
        }

        if (info.getRequestCount() <
                config.getMaxRequests()) {

            info.incrementRequestCount();
            return true;
        }

        return false;
    }
}





// we have different Algorithm --> strategy
// we have different config for each strategy
// we have different user with different tier
