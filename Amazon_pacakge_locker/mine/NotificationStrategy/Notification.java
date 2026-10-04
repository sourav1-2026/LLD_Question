package LLD_question.Amazon_pacakge_locker.mine.NotificationStrategy;

import LLD_question.Amazon_pacakge_locker.mine.model.Package;

public interface Notification {
        void sendNotification(String message, String recipient, String sender, Package packageId);
}
