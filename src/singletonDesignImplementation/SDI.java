package singletonDesignImplementation;


class Logger {

    // Single object created inside the class
    private static Logger instance = new Logger();

    // Private constructor prevents outside object creation
    private Logger() {
    }

    // Provides access to the same object
    public static Logger getInstance() {
        return instance;
    }

    void log(String message) {
        System.out.println("Log: " + message);
    }
}
public class SDI {
    public static void main(String[] args) {
        Logger obj1 = Logger.getInstance();
        Logger obj2 = Logger.getInstance();

        obj1.log("Application Started");

        System.out.println(obj1 == obj2);

    }
}
