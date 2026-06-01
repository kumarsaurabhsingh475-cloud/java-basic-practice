package contract;

import java.util.Objects;

public class Student {

    private String firstname;

    private String lastname;

    private Integer rollNumber;

    private String department;

    public Student() {
    }

    public Student(String firstname, String lastname, Integer rollNumber, String department) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.rollNumber = rollNumber;
        this.department = department;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public Integer getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(Integer rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(firstname, student.firstname) && Objects.equals(lastname, student.lastname) && Objects.equals(rollNumber, student.rollNumber) && Objects.equals(department, student.department);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstname, lastname, rollNumber, department);
    }
}
