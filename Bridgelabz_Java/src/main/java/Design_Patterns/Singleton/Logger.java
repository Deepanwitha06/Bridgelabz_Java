package Design_Patterns.Singleton;

/*
 * Class: Logger
 * Design Pattern: Singleton
 * Purpose: Ensures only one Logger object is created
 */

public class Logger {

    private static Logger instance;

    private Logger() {

    }

    public static Logger getInstance() {
        if(instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String message) {
        System.out.println("Log: " + message);
    }
}