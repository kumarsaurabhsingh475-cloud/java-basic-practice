package eight_may.sample;

public class Main {

    public static void main(String[] args) {
        Employee e1 = new Employee(1L, "Saurabh", "Math");
        Employee e2 = new Employee(1L, "Saurabh", "Science");

        System.out.println(e1.hashCode());
        System.out.println(e2.hashCode());

        System.out.println(e1.equals(e2));
    }
}
