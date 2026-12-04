package Design_Patterns.DecoratorPattern;
/*
 * Class: MilkDecorator
 * Purpose: Adds milk functionality to coffee.
 */

public class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double cost() {
        return coffee.cost() + 10;
    }

    @Override
    public String description() {
        return coffee.description() + " + Milk";
    }
}