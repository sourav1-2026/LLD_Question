package LLD_question.MeetingSchedular;

import LLD_question.MeetingSchedular.Decorator.AcDecorator;
import LLD_question.MeetingSchedular.Decorator.RoomFeature;
import LLD_question.MeetingSchedular.Decorator.TvDecorator;
import LLD_question.MeetingSchedular.Decorator.WhiteBoardDecorator;
import LLD_question.MeetingSchedular.Decorator.impl.BasicRoom;
import LLD_question.MeetingSchedular.Entity.MeetingRoom;
import LLD_question.MeetingSchedular.Observer.Participant;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


public class BookingService {
    static BookingService instance;

    public static BookingService getInstance() {
        if(instance==null){
            instance=new BookingService();
        }
        return instance;
    }

    private List<MeetingRoom> rooms=new ArrayList<>();
    private List<Booking> bookings=new ArrayList<>();

    public void addRoom(MeetingRoom room){
        rooms.add(room);
    }

    public boolean isRoomAvailable(MeetingRoom room, Booking booking){
        for(Booking b: bookings){
            if(b.getRoom().equals(room) && b.getStartTime().before(booking.getEndTime()) && b.getEndTime().after(booking.getStartTime())){
                return false;
            }
        }
        return true;
    }


    public void boookRoom(Booking booking){
        if(isRoomAvailable(booking.getRoom(), booking)){
            bookings.add(booking);
            System.out.println("Room booked successfully");

            RoomFeature roomFeature=new BasicRoom();
            for(String feature: booking.getFeatures()){
                if(feature.equals("TV")){
                    roomFeature=new TvDecorator(roomFeature);
                }else if(feature.equals("Whiteboard")){
                    roomFeature=new WhiteBoardDecorator(roomFeature);
                }else if(feature.equals("Ac")){
                    roomFeature=new AcDecorator(roomFeature);
                }
            }

            System.out.println("Room features: "+roomFeature.getDescription());

            for(Participant participant: booking.getParticipants()){
                participant.update("Your meeting is scheduled in room "+booking.getRoom().getRoomName()+" from "+booking.getStartTime()+" to "+booking.getEndTime());
            }
        }else{
            System.out.println("Room is not available for the given time slot");
        }
    }


    public List<MeetingRoom> getAvailableRooms(Date startTime, Date endTime){
        List<MeetingRoom> availableRooms=new ArrayList<>();
        for(MeetingRoom room: rooms){
            boolean isAvailable=true;
            for(Booking booking: bookings){
                if(booking.getRoom().equals(room) && booking.getStartTime().before(endTime) && booking.getEndTime().after(startTime)){
                    isAvailable=false;
                    break;
                }
            }
            if(isAvailable){
                availableRooms.add(room);
            }
        }
        return availableRooms;
    }

}
