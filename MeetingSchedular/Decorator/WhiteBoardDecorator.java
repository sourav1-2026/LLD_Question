package LLD_question.MeetingSchedular.Decorator;

public class WhiteBoardDecorator extends RoomDecorator{
    public WhiteBoardDecorator(RoomFeature decoratedRoom) {
        super(decoratedRoom);
    }

    @Override
    public String getDescription() {
        decoratedRoom.getDescription();
        return "Whiteboard added to the room";
    }
}
