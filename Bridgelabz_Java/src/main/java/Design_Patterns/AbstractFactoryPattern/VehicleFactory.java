package Design_Patterns.AbstractFactoryPattern;
/*
 * Abstract Class: VehicleFactory
 * Purpose: Defines methods for creating vehicle families.
 */

public abstract class VehicleFactory {

    public abstract Car getCar();

    public abstract Bike getBike();
}
