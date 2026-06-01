package comparator;

public class Employee implements Comparable<Employee> {
    private Integer id;
    private String firstname;
    private String lastname;
    private String department;

    /**
     *     What does it mean the return-type to be int of compareTo method in the Comparable<T> interface ?
     *      1. Negative value : Argument value is the greater than this object
     *      2. Positive value : Argument value is lesser than this object
     *      3. Zero : they both are same
     */

    /**
     * @param o the object to be compared.
     * first or naive way of implementing compareTo method on the id very basic way
     * @return integer value
     *
     * If we are comparing the Integer,
     * below is the way of implementation
     */
    @Override
    public int compareTo(Employee o) {
        if (this.id < o.id) {
            return -1;
        } else if (this.id > o.id) {
            return 1;
        } else {
            return 0;
        }
    }

    /**
     * Second way of implementing compareTo method on the id
     */
    /*@Override
    public int compareTo(Employee o) {
        return this.id - o.id;
    }*/

    /**
     * If we are comparing the String,
     * String class has its own implementation which is going to apply below.
     */
    /*@Override
    public int compareTo(Employee o) {
        return this.firstname.compareTo(o.firstname);
    }*/

    public Employee(Integer id, String firstname, String lastname, String department) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.department = department;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", firstname='" + firstname + '\'' +
                ", lastname='" + lastname + '\'' +
                ", department='" + department + '\'' +
                '}';
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
