package passbyvalue;

public class Check {

    public void swap(Employee employee) {
        int temp = employee.id1;
        employee.id1 = employee.id2;
        employee.id2 = temp;
    }

}
