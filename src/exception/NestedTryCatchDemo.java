package exception;

public class NestedTryCatchDemo {

    public static void main(String[] args) {
        try {
            System.out.println("Outer try started");
            methodA();
        } catch (Exception e) {
            System.out.println("Outer catch: " + e.getMessage());
        }
        System.out.println("Program continues...");
    }

    static void methodA() {
        try {
            System.out.println("methodA try started");
            methodB();
        } catch (Exception e) {
            System.out.println("methodA catch: " + e.getMessage());
        }
    }

    static void methodB() {
        try {
            System.out.println("methodB try started");
            int result = 10 / 0; // This will throw ArithmeticException
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("methodB catch: " + e.getMessage());
            // Uncomment the next line to rethrow and let outer blocks handle it
            // throw e;
        }
    }
}