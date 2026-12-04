package Design_Patterns.AbstractFactoryPattern;
/*
 * Class: SUV
 * Purpose: Implements the Car interface.
 */

public class SUV implements Car {

    @Override
    public void drive() {
        System.out.println("Driving SUV");
    }
}