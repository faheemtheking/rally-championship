public class AsphaltCar extends RallyCar {

    // downforce is the aerodynamic force that pushes the car into the road
    // more downforce = faster cornering on smooth roads
    private double downforce; // in Newtons

    public AsphaltCar(String make, String model, int horsepower, double downforce) {
        super(make, model, horsepower);
        this.downforce = downforce;
    }

    public double getDownforce() {
        return downforce;
    }

    // performance formula for asphalt - horsepower matters more here (1.5 multiplier)
    // and we also factor in the aerodynamic downforce
    @Override
    public double calculatePerformance() {
        return (getHorsepower() * 1.5) + (downforce * 0.3);
    }
}
