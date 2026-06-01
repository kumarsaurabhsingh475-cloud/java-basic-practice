package oops.abstraction.interfaces;

public interface TestInterface {
    static String printStaticMessage(String message) {
        return message;
    }
    void printAbstractMethod(String message);

    default String greet(String message) {
        String formatMessage = String.format("Hi %s %s %s", "I am in default method,", "I am learning", "oops.abstraction in Java.");
        System.out.println(formatMessage);
        return "Hi, " + message;
    }

}
