package LLD_question.Amazon_pacakge_locker.mine.NotificationStrategy;

import LLD_question.Amazon_pacakge_locker.mine.model.Package;
import LLD_question.Amazon_pacakge_locker.mine.model.User;

public class Email implements Notification{
    @Override
    public void sendNotification(String message,  String recipient, String sender,Package packageId) {
            // code to send email notification


            System.out.println("Email sent to recipient: " + packageId.getRecipient().getName() + " at " + packageId.getRecipient().getPhoneNumber());
            System.out.println("Email sent to delivery person: " + packageId.getDeliveryPerson().getName() + " at " + packageId.getDeliveryPerson().getPhoneNumber());
        System.out.println("Email notification sent: " + message);

    }
}
