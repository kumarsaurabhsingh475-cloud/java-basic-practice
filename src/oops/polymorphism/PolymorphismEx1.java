package oops.polymorphism;

public class PolymorphismEx1 {
    public static void main(String[] args) {

        One o = new Two();
        o.calculate(25);

        Two t = new Two();
        t.calculate(25);

    }
}

class One {
//    static void calculate(int number) {
    void calculate(int number) {
        System.out.println("Square = " + number * number);
    }
}

class Two extends One {

//    static void calculate(int number) {
    void calculate(int number) {
        System.out.println("Square root = " + Math.sqrt(number));
    }
}
