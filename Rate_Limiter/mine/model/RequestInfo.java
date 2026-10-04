package LLD_question.Rate_Limiter.mine.model;

public class RequestInfo {
    private int requestCount;
    private long lastRequestTime;

    public RequestInfo(int requestCount, long lastRequestTime) {
        this.requestCount = requestCount;
        this.lastRequestTime = lastRequestTime;
    }

    public int getRequestCount() {
        return requestCount;
    }

    public void incrementRequestCount() {
        this.requestCount++;
    }

    public long getLastRequestTime() {
        return lastRequestTime;
    }

    public void reset(long currentTime){
        this.requestCount = 0;
        this.lastRequestTime = System.currentTimeMillis();
    }
}
