package LLD_question.Amazon_pacakge_locker.mine.OtpService;

import LLD_question.Amazon_pacakge_locker.mine.Locker;

public class OtpService {


    public String generateOtp(Locker locker){
        // logic to generate otp
        String otp="1234";
        locker.setOtp(otp);
        return otp;
    }

        public boolean validateOtp(String otp,Locker locker){
            // logic to validate otp
            if(locker.getOtp().equals(otp)){
               return true;
            }
            return false;
        }
}
