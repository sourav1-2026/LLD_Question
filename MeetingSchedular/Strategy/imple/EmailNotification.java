package LLD_question.MeetingSchedular.Strategy.imple;

import LLD_question.MeetingSchedular.Strategy.NotificationStrategy;

public class EmailNotification implements NotificationStrategy {

    @Override
    public void senNotification(String recipient, String message) {
        System.out.println("Sending email to " + recipient + " with message: " + message);
    }
}
