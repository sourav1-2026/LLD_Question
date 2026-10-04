package LLD_question.Amazon_pacakge_locker.mine;

import java.util.ArrayList;
import java.util.List;

public class LockerCenter {
    List<Locker> lockerList=new ArrayList<>();

    public void addLocker(Locker locker){
        lockerList.add(locker);
    }

    public void removeLocker(Locker locker){
        lockerList.remove(locker);
    }

    public List<Locker> getLockerList() {
        return lockerList;
    }

    public void setLockerList(List<Locker> lockerList) {
        this.lockerList = lockerList;
    }


}
