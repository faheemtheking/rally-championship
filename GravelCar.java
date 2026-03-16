

public class GravelCar extends RallyCar {

    // gravel cars have long suspension travel - this is what makes them good on gravel
    private double suspensionTravel; // in millimetres

    // constructor - calls the parent constructor first, then sets the extra gravel-specific field
    public GravelCar(String make, String model, int horsepower, double suspensionTravel) {
        super(make, model, horsepower); // this calls RallyCar's constructor
        this.suspensionTravel = suspensionTravel;
    }

    public double getSuspensionTravel() {
        return suspensionTravel;
    }

    // performance formula for gravel - horsepower matters but so does the suspension
    // I multiply horsepower by 1.2 and add half the suspension travel value
    @Override
    public double calculatePerformance() {
        return (getHorsepower() * 1.2) + (suspensionTravel * 0.5);
    }
}
