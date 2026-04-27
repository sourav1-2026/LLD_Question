package LLD_question.Template_strategy_difference;


class Vehicle {
    String number;

    Vehicle(String number) {
        this.number = number;
    }
}

class ParkingSlot {
    private boolean occupied = false;

    public boolean isOccupied() {
        return occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }
}

class Ticket {
    String info;

    Ticket(String info) {
        this.info = info;
    }

    public String toString() {
        return info;
    }
}



interface TicketStrategy {
    Ticket generateTicket(Vehicle v, ParkingSlot slot);
}

class StandardTicketStrategy implements TicketStrategy {
    public Ticket generateTicket(Vehicle v, ParkingSlot slot) {
        return new Ticket("Standard Ticket for " + v.number);
    }
}

class VipTicketStrategy implements TicketStrategy {
    public Ticket generateTicket(Vehicle v, ParkingSlot slot) {
        return new Ticket("VIP Ticket for " + v.number);
    }
}


abstract class ParkingWay {

    protected TicketStrategy ticketStrategy;

    public ParkingWay(TicketStrategy ticketStrategy) {
        this.ticketStrategy = ticketStrategy;
    }

    public final Ticket park(Vehicle v) {
        ParkingSlot slot = findSlot(v);
        assignSlot(slot);
        return ticketStrategy.generateTicket(v, slot);
    }

    protected abstract ParkingSlot findSlot(Vehicle v);

    private void assignSlot(ParkingSlot slot) {
        slot.setOccupied(true);
    }
}

class NearestParking extends ParkingWay {

    public NearestParking(TicketStrategy ticketStrategy) {
        super(ticketStrategy);
    }

    protected ParkingSlot findSlot(Vehicle v) {
        System.out.println("Nearest Slot Allocated");
        return new ParkingSlot();
    }
}

class EntranceParking extends ParkingWay {

    public EntranceParking(TicketStrategy ticketStrategy) {
        super(ticketStrategy);
    }

    protected ParkingSlot findSlot(Vehicle v) {
        System.out.println("Entrance Slot Allocated");
        return new ParkingSlot();
    }
}


public class TemplateDemo {
    public static void main(String[] args) {

        Vehicle v = new Vehicle("KA01");

        ParkingWay way = new NearestParking(new StandardTicketStrategy());
        System.out.println(way.park(v));

//        // 🔄 Change ticket strategy → EASY
        way.ticketStrategy = new VipTicketStrategy();
        System.out.println(way.park(v));
//
//        // 🔥 Change slot logic → HARD (new object required)
//        way = new EntranceParking(new VipTicketStrategy());
//        System.out.println(way.park(v));
    }
}

