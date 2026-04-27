package LLD_question.MeetingSchedular;

import LLD_question.MeetingSchedular.Entity.MeetingRoom;
import LLD_question.MeetingSchedular.Observer.Participant;
import LLD_question.MeetingSchedular.Strategy.imple.EmailNotification;
import LLD_question.MeetingSchedular.Strategy.imple.SmsNotification;

import java.util.Date;

public class client {

    public static void main(String[] args) {
        BookingService bookingService=new BookingService();
        MeetingRoom room1=new MeetingRoom( 10,"Room A");
        MeetingRoom room2=new MeetingRoom( 20,"Room B");

        bookingService.addRoom(room1);
        bookingService.addRoom(room2);

      Date startTime=new Date(2024, 6, 1, 10, 0);
        Date endTime=new Date(2024, 6, 1, 11, 0);

        Participant alice=new Participant("alice",new EmailNotification());
        Participant bob=new Participant("bod",new SmsNotification());

            Booking booking=new Booking.Builder(room1, startTime, endTime)
                    .addParticipant(alice).addParticipant(bob).requireTV(true).requireWhiteboard(true).build();

            bookingService.boookRoom(booking);

        System.out.println(booking);


//        for(MeetingRoom room: bookingService.room){
//            System.out.println("Available room: "+room.getRoomName());
//        }

    }
}
