package Design_Patterns.AbstractFactoryPattern;
/*
 * Class: BikeFactory
 * Purpose: Creates a family of bike objects.
 */

public class BikeFactory extends VehicleFactory {

    @Override
    public Car getCar() {
        return null;
    }

    @Override
    public Bike getBike() {
        return new SportsBike();
    }
}
