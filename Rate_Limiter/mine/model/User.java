package LLD_question.Rate_Limiter.mine.model;

import LLD_question.Rate_Limiter.mine.Enum.TierType;


// User has a Tier

public class User {
    private final String userId;
    private final TierType tierType;

    public User(String userId, TierType tierType) {
        this.userId = userId;
        this.tierType = tierType;
    }

    public String getUserId() {
        return userId;
    }

    public TierType getTierType() {
        return tierType;
    }
}
