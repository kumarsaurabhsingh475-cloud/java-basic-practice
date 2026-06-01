package passbyvalue;

public class PassObject {
    public static void main(String[] args) {
        Employee employee = new Employee(10, 30);
        Check check = new Check();
        System.out.println(employee.id1 + " " + employee.id2);
        check.swap(employee);
        System.out.println(employee.id1 + " " + employee.id2);
    }
}
