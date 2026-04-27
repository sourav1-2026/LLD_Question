package LLD_question.MeetingSchedular.Strategy.imple;

import LLD_question.MeetingSchedular.Strategy.NotificationStrategy;

public class SmsNotification implements NotificationStrategy {
    @Override
    public void senNotification(String recipient, String message) {
        System.out.println("Sending SMS to " + recipient + " with message: " + message);
    }
}
