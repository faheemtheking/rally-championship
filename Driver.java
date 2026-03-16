

public class Driver {

    // these are the basic details every driver needs
    private String name;
    private String country;
    private int points;
    private RallyCar car; // the car assigned to this driver (can be swapped between races)

    // constructor - we always need a name, country and car when creating a driver
    // points start at 0 because they haven't raced yet
    public Driver(String name, String country, RallyCar car) {
        this.name = name;
        this.country = country;
        this.car = car;
        this.points = 0;
    }

    // getters so other classes can read the driver info
    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public int getPoints() {
        return points;
    }

    public RallyCar getCar() {
        return car;
    }

    // setter for car because drivers switch cars between gravel and asphalt races
    public void setCar(RallyCar car) {
        this.car = car;
    }

    // this method adds points to the driver after a race finishes
    public void addPoints(int pointsToAdd) {
        this.points += pointsToAdd;
    }

    // toString so we can print driver info nicely in the standings
    @Override
    public String toString() {
        return name + " (" + country + "): " + points + " points";
    }
}
