package comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Employee employee1 = new Employee(1, "Sankalp", "Saxena", "Spring Dev");
        Employee employee2 = new Employee(2, "Chandrika", "Amlakanti", "SQL Dev");
        Employee employee3 = new Employee(3, "Mohit", "Kumar", "Node Dev");

        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(employee3);
        employeeList.add(employee1);
        employeeList.add(employee2);

//        employeeList.sort(null);
//        System.out.println(employeeList);

        System.out.println();

        employeeList.sort(new EmployeeLastnameComparator());

        Collections.sort(employeeList, new EmployeeLastnameComparator());


        System.out.println(employeeList);

        System.out.println();

    }
}
