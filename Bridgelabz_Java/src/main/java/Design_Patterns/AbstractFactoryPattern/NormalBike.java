package Design_Patterns.AbstractFactoryPattern;
/*
 * Class: NormalBike
 * Purpose: Implements the Bike interface.
 */

public class NormalBike implements Bike {

    @Override
    public void ride() {
        System.out.println("Riding Normal Bike");
    }
}