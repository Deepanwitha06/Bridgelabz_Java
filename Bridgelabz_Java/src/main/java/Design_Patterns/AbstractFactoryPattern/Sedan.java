package Design_Patterns.AbstractFactoryPattern;
/*
 * Class: Sedan
 * Purpose: Implements the Car interface.
 */

public class Sedan implements Car {

    @Override
    public void drive() {
        System.out.println("Driving Sedan");
    }
}