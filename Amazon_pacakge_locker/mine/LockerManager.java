package LLD_question.Amazon_pacakge_locker.mine;

import LLD_question.Amazon_pacakge_locker.mine.NotificationStrategy.Notification;
import LLD_question.Amazon_pacakge_locker.mine.OtpService.OtpService;
import LLD_question.Amazon_pacakge_locker.mine.model.Package;
import LLD_question.Amazon_pacakge_locker.mine.strategy.assignLockerStrategy;

public class LockerManager {

    private LockerSystem lockerSystem;

    private OtpService otpService;

    public LockerManager(LockerSystem lockerSystem) {
        this.lockerSystem = lockerSystem;
    }


    // Delivery flow

    public String assignLocker(assignLockerStrategy assignLockerStrategy, Package packageId, Notification notification){
        Locker locker=lockerSystem.assignLockerToDelivery(assignLockerStrategy,packageId,"");
        if(locker!=null){
            String otp= otpService.generateOtp(locker);
            notification.sendNotification(otp,packageId.getRecipient().getPhoneNumber(),"Delivery",packageId);
            return locker.getLockerId();
        }
        return null;
    }


    public boolean releaseLocker(Locker locker){
         return lockerSystem.releaseLocker(locker);
    }


    public void returnPackage(Package packageId,Notification notification){
        Locker locker=lockerSystem.getreturnLocker(packageId);
        if(locker!=null){
            notification.sendNotification("reetutn otp",packageId.getDeliveryPerson().getPhoneNumber(),"User return",packageId);
        }
    }
}
