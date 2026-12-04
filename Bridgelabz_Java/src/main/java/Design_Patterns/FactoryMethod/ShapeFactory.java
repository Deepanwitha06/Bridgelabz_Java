package Design_Patterns.FactoryMethod;
/*
 * Class: ShapeFactory
 * Purpose: Creates appropriate Shape objects based on input
 */

public class ShapeFactory {

    public static Shape getShape(String type) {

        if(type.equalsIgnoreCase("circle")) {
            return new Circle();
        } else if(type.equalsIgnoreCase("rectangle")) {
            return new Rectangle();
        }

        throw new IllegalArgumentException("Invalid shape type");
    }
}
