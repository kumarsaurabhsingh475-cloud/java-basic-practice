package comparator.learning_v2;

import java.util.*;

class Employee {

    private String department;
    private int salary;
    private String name;

    public Employee(String department, int salary, String name) {
        this.department = department;
        this.salary = salary;
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public int getSalary() {
        return salary;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return department + " | " + salary + " | " + name;
    }
}

public class Main {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(

            new Employee("IT", 90000, "Rahul"),
            new Employee("HR", 70000, "Aman"),
            new Employee("IT", 90000, "Ankit"),
            new Employee("Finance", 85000, "Priya"),
            new Employee("HR", 70000, "Zoya"),
            new Employee("Finance", 85000, "Aditi"),
            new Employee("IT", 75000, "Vikas"),
            new Employee("HR", 60000, "Karan"),
            new Employee("Finance", 95000, "Neha"),
            new Employee("IT", 75000, "Abhishek")
        );

        employees.forEach(System.out::println);


        System.out.println("++++++++++++++++++++++++++");
        employees.sort(Comparator.comparing(Employee::getDepartment).thenComparing(Employee::getSalary).thenComparing(Employee::getName));

        employees.forEach(System.out::println);
    }
}