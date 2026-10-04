package LLD_question.Uber.mine.strategy;

import LLD_question.Uber.mine.User;
import LLD_question.Uber.mine.bookingRequest;

import java.util.List;

public interface FindRiderStrategy {

    public List<User> findRider(List<User> rider, bookingRequest request);
}
