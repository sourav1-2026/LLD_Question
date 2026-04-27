package LLD_question.MeetingSchedular.Decorator;

public class AcDecorator extends RoomDecorator{
    public AcDecorator(RoomFeature decoratedRoom) {
        super(decoratedRoom);
    }

    @Override
    public String getDescription() {
        decoratedRoom.getDescription();
        return "";
    }
}
