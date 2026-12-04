package Design_Patterns.FactoryMethod;
/*
 * Class: Main
 * Purpose: Tests the Factory Method Design Pattern
 */

public class Main {
    public static void main(String[] args) {
        // Get objects through the factory
        Shape shape1 = ShapeFactory.getShape("circle");
        Shape shape2 = ShapeFactory.getShape("rectangle");

        // Call the draw method
        shape1.draw();
        shape2.draw();
    }
}