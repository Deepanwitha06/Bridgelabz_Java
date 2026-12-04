package Design_Patterns.AbstractFactoryPattern;
/*
 * Class: Main
 * Purpose: Demonstrates Abstract Factory Pattern.
 */

public class Main {
    public static void main(String[] args) {
        VehicleFactory carFactory = new CarFactory();

        Car car = carFactory.getCar();
        car.drive();

        VehicleFactory bikeFactory = new BikeFactory();

        Bike bike = bikeFactory.getBike();
        bike.ride();
    }
}