package comparator;

import java.util.Comparator;

public class EmployeeLastnameComparator implements Comparator<Employee> {

    @Override
    public int compare(Employee object1, Employee object2) {
        return object1.getLastname().compareTo(object2.getLastname());
    }
}
