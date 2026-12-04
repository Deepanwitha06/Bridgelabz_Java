package Design_Patterns.DecoratorPattern;
/*
 * Class: SimpleCoffee
 * Purpose: Provides basic coffee implementation.
 */

public class SimpleCoffee implements Coffee {
    @Override
    public double cost() {
        return 50;
    }

    @Override
    public String description() {
        return "Simple Coffee";
    }
}
