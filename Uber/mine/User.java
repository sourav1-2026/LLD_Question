package LLD_question.Uber.mine;

public  abstract class User {
    private String name;
    private String phoneNumber;
    private UserType userType;
    private String location;

    public void setLocation(String location) {
        this.location = location;
    }

    public User(String name, String phoneNumber, UserType userType, String location) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.userType = userType;
        this.location=location;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public UserType getUserType() {
        return userType;
    }

    public String getLocation(){
        return location;
    } ;

    public abstract void notify(String message);
}
