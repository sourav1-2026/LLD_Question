package LLD_question.Amazon_pacakge_locker.mine;

import LLD_question.Amazon_pacakge_locker.mine.NotificationStrategy.Email;
import LLD_question.Amazon_pacakge_locker.mine.NotificationStrategy.Notification;
import LLD_question.Amazon_pacakge_locker.mine.strategy.NewLocker;
import LLD_question.Amazon_pacakge_locker.mine.strategy.assignLockerStrategy;

import java.util.ArrayList;
import java.util.List;

public class client {
    public static void main(String[] args) {
        Locker locker1=new Locker();
        locker1.setLockerId("L1");
        locker1.setOccupied(false);

        Locker locker2=new Locker();
        locker2.setLockerId("L2");
        locker2.setOccupied(false);

        LockerCenter lockerCenter=new LockerCenter();
        lockerCenter.addLocker(locker1);
        lockerCenter.addLocker(locker2);



         LockerSystem lockerSystem=LockerSystem.getInstance();
         lockerSystem.setLockerCenters(List.of(lockerCenter));


         LockerManager lockerManager=new LockerManager(lockerSystem);
         assignLockerStrategy assignLockerStrategy=new NewLocker();
        Notification notification=new Email();
//        String locerId= lockerManager.assignLocker(assignLockerStrategy,"P1",notification);

    }
}
