package Design_Patterns.DecoratorPattern;
/*
 * Abstract Class: CoffeeDecorator
 * Purpose: Provides a base for adding coffee features.
 */

public abstract class CoffeeDecorator implements Coffee {
    protected Coffee coffee;

    public CoffeeDecorator(Coffee coffee) {
        this.coffee=coffee;
    }
}