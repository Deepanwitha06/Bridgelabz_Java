package Design_Patterns.FactoryMethod;
/*
 * Class: Circle
 * Purpose: Implements Shape to draw a circle
 */

public class Circle implements Shape {

    @Override
    public void draw() {
        System.out.println("Drawing Circle");
    }
}