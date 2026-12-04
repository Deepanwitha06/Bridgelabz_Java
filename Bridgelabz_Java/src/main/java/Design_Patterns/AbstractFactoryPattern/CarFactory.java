package Design_Patterns.AbstractFactoryPattern;
/*
 * Class: CarFactory
 * Purpose: Creates a family of car objects.
 */

public class CarFactory extends VehicleFactory {

    @Override
    public Car getCar() {
        return new Sedan();
    }

    @Override
    public Bike getBike() {
        return null;
    }
}