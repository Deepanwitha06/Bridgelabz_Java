package Design_Patterns.DecoratorPattern;
/*
 * Class: Main
 * Purpose: Demonstrates Decorator Pattern.
 */

public class Main {
    public static void main(String[] args) {
        Coffee coffee = new SimpleCoffee();

        System.out.println(coffee.description());
        System.out.println("Cost: " + coffee.cost());

        Coffee milkCoffee = new MilkDecorator(coffee);

        System.out.println("\n" + milkCoffee.description());
        System.out.println("Cost: " + milkCoffee.cost());

        Coffee milkSugarCoffee =
                new SugarDecorator(milkCoffee);

        System.out.println("\n" + milkSugarCoffee.description());
        System.out.println("Cost: " + milkSugarCoffee.cost());
    }
}