package Design_Patterns.Singleton;
/*
 * Design Pattern: Singleton
 * Purpose: Tests whether multiple calls return the same object
 */

public class Main {
    public static void main(String[] args) {
        // Get the Singleton instance
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        // Compare both object references
        System.out.println("Same object: " + (logger1 == logger2));

        logger1.log("Application started");
        logger2.log("User logged in");
    }
}
