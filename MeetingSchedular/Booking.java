package LLD_question.MeetingSchedular;

import LLD_question.MeetingSchedular.Entity.MeetingRoom;
import LLD_question.MeetingSchedular.Observer.Participant;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Booking {

    private MeetingRoom room;
    private Integer bookingId;
    private Date startTime;
    private Date endTime;
    private List<Participant> participants;
    private List<String> features;
    // run time

    public Booking(Builder builder) {
        this.room = builder.room;
        this.bookingId = builder.bookingId;
        this.startTime = builder.startTime;
        this.endTime =builder.endTime;
        this.participants = builder.participants;
        this.features = new ArrayList<>();
        if(builder.tvequired) this.features.add("TV");
        if(builder.whiteboardRequired) this.features.add("Whiteboard");
        if(builder.videoConferencingRequired) this.features.add("Video Conferencing");
    }


    public MeetingRoom getRoom() {
        return room;
    }

    public void setRoom(MeetingRoom room) {
        this.room = room;
    }

    public Integer getBookingId() {
        return bookingId;
    }

    public void setBookingId(Integer bookingId) {
        this.bookingId = bookingId;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    public List<Participant> getParticipants() {
        return participants;
    }

    public void setParticipants(List<Participant> participants) {
        this.participants = participants;
    }

    public List<String> getFeatures() {
        return features;
    }

    public void setFeatures(List<String> features) {
        this.features = features;
    }

    public static class Builder{
        private MeetingRoom room;
        private Integer bookingId;
        private Date startTime;
        private Date endTime;
        private List<Participant> participants;
        private boolean tvequired;
        private boolean whiteboardRequired;
        private boolean videoConferencingRequired;

        public Builder(MeetingRoom room, Date startTime, Date endTime) {
            this.room = room;
            this.startTime = startTime;
            this.endTime = endTime;
        }

        public Builder addParticipant(Participant participant){
            if(this.participants == null) this.participants = new ArrayList<>();
            this.participants.add(participant);
            return this;
        }
        public  Builder requireTV(boolean tvequired){
            this.tvequired = tvequired;
            return this;
        }
        public Builder requireWhiteboard(boolean whiteboardRequired){
            this.whiteboardRequired = whiteboardRequired;
            return this;
        }
        public Builder requireVideoConferencing(boolean videoConferencingRequired){
            this.videoConferencingRequired = videoConferencingRequired;
            return this;
        }

        public Booking build(){
            return new Booking(this);
        }


    }

}
