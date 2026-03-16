
public abstract class RallyCar {

    // every car has these basic properties
    private String make;   // e.g. "Toyota"
    private String model;  // e.g. "GR Yaris Rally1"
    private int horsepower;

    // constructor for the basic car info
    public RallyCar(String make, String model, int horsepower) {
        this.make = make;
        this.model = model;
        this.horsepower = horsepower;
    }

    // getters
    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getHorsepower() {
        return horsepower;
    }

    // this method is abstract because gravel and asphalt cars
    // calculate performance differently - each subclass has its own formula
    public abstract double calculatePerformance();

    @Override
    public String toString() {
        return make + " " + model + " (" + horsepower + " HP)";
    }
}
