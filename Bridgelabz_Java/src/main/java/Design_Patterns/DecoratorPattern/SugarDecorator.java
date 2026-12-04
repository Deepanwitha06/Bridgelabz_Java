package Design_Patterns.DecoratorPattern;
/*
 * Class: SugarDecorator
 * Purpose: Adds sugar functionality to coffee.
 */

public class SugarDecorator extends CoffeeDecorator {
    public SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double cost() {
        return coffee.cost() + 5;
    }

    @Override
    public String description() {
        return coffee.description() + " + Sugar";
    }
}