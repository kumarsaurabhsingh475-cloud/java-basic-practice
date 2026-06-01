package contract;

public class Test {

    public static void main(String[] args) {
        Student student1 = new Student("Gopal", "Krishna", 1, "B.Tech");
        Student student2 = new Student("Goal", "Krishna", 1, "B.Tech");

        System.out.println(student1.hashCode());
        System.out.println(student2.hashCode());

        System.out.println(student2.equals(student1));


    }
}
