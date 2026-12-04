package Design_Patterns.FactoryMethod;
/*
 * Class: Rectangle
 * Purpose: Implements Shape to draw a rectangle
 */

public class Rectangle implements Shape {

    @Override
    public void draw() {
        System.out.println("Drawing Rectangle");
    }
}