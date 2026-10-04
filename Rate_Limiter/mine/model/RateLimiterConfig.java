package LLD_question.Rate_Limiter.mine.model;



public class RateLimiterConfig {

    private final int maxRequests;
    private final long windowSizeInMillis;

    private final boolean loggingEnabled;
    private final boolean alertEnabled;
    private final boolean autoBlockEnabled;

    private final int alertThreshold;

    private RateLimiterConfig(Builder builder) {
        this.maxRequests = builder.maxRequests;
        this.windowSizeInMillis = builder.windowSizeInMillis;
        this.loggingEnabled = builder.loggingEnabled;
        this.alertEnabled = builder.alertEnabled;
        this.autoBlockEnabled = builder.autoBlockEnabled;
        this.alertThreshold = builder.alertThreshold;
    }

    public int getMaxRequests() {
        return maxRequests;
    }

    public long getWindowSizeInMillis() {
        return windowSizeInMillis;
    }

    public boolean isLoggingEnabled() {
        return loggingEnabled;
    }

    public boolean isAlertEnabled() {
        return alertEnabled;
    }

    public boolean isAutoBlockEnabled() {
        return autoBlockEnabled;
    }

    public int getAlertThreshold() {
        return alertThreshold;
    }


    public static class Builder{
        private int maxRequests;
        private long windowSizeInMillis;
        private boolean loggingEnabled;
        private boolean alertEnabled;
        private boolean autoBlockEnabled;
        private int alertThreshold;

        public Builder setMaxRequests(int maxRequests) {
            this.maxRequests = maxRequests;
            return this;
        }

        public Builder setWindowSizeInMillis(long windowSizeInMillis) {
            this.windowSizeInMillis = windowSizeInMillis;
            return this;
        }

        public Builder setLoggingEnabled(boolean loggingEnabled) {
            this.loggingEnabled = loggingEnabled;
            return this;
        }

        public Builder setAlertEnabled(boolean alertEnabled) {
            this.alertEnabled = alertEnabled;
            return this;
        }

        public Builder setAutoBlockEnabled(boolean autoBlockEnabled) {
            this.autoBlockEnabled = autoBlockEnabled;
            return this;
        }

        public Builder setAlertThreshold(int alertThreshold) {
            this.alertThreshold = alertThreshold;
            return this;
        }

        public RateLimiterConfig build() {
            return new RateLimiterConfig(this);
        }
    }


}
