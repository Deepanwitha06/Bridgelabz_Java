package Design_Patterns.AbstractFactoryPattern;
/*
 * Class: SportsBike
 * Purpose: Implements the Bike interface.
 */

public class SportsBike implements Bike {

    @Override
    public void ride() {
        System.out.println("Riding Sports Bike");
    }
}