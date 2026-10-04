package LLD_question.Amazon_pacakge_locker.mine;

import LLD_question.Amazon_pacakge_locker.mine.model.Package;

import java.util.Date;

public class Locker {
    private boolean occupied;
    private Package pacakge;
    private String lockerId;

    public void setPacakge(Package pacakge) {
        this.pacakge = pacakge;
    }

    private String otp;
    private String assignDate;

    public String getAssignDate() {
        return assignDate;
    }

    public void setAssignDate(String assignDate) {
        this.assignDate = assignDate;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }

    public String getLockerId() {
        return lockerId;
    }

    public void setLockerId(String lockerId) {
        this.lockerId = lockerId;
    }

    public Package getPacakge() {
        return pacakge;
    }

    public void setPackage(Package pacakge) {
        this.pacakge = pacakge;
    }
}
