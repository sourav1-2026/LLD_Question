package LLD_question.MeetingSchedular.Observer;

import LLD_question.MeetingSchedular.Strategy.NotificationStrategy;

public class Participant implements Observer{

    private String name;
    private NotificationStrategy notificationStrategy;


    @Override
    public void update(String message) {
        notificationStrategy.senNotification(name,message);
    }

    public Participant(String name, NotificationStrategy notificationStrategy) {
        this.name = name;
        this.notificationStrategy = notificationStrategy;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public NotificationStrategy getNotificationStrategy() {
        return notificationStrategy;
    }

    public void setNotificationStrategy(NotificationStrategy notificationStrategy) {
        this.notificationStrategy = notificationStrategy;
    }
}
