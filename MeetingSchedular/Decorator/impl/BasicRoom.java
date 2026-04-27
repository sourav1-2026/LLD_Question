package LLD_question.MeetingSchedular.Decorator.impl;

import LLD_question.MeetingSchedular.Decorator.RoomFeature;

public class BasicRoom implements RoomFeature {


    @Override
    public String getDescription() {
        return "Basic Room with standard amenities";
    }
}
