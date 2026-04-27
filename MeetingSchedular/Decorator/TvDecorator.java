package LLD_question.MeetingSchedular.Decorator;

public class TvDecorator extends RoomDecorator{

    public TvDecorator(RoomFeature decoratedRoom) {
        super(decoratedRoom);
    }

    @Override
    public String getDescription() {
        decoratedRoom.getDescription();
        return "TV added to the room";
    }
}
