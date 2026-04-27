package LLD_question.MeetingSchedular.Decorator;

public abstract class RoomDecorator implements RoomFeature {
    protected RoomFeature decoratedRoom;

    public RoomDecorator(RoomFeature decoratedRoom) {
        this.decoratedRoom = decoratedRoom;
    }
}
