package collections.set_example;

import java.time.LocalDateTime;

public class PersonSet implements java.io.Serializable, Comparable<PersonSet> {
    private Integer id;
    private String name;
    private LocalDateTime lastFetchedFromDB = LocalDateTime.now();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public PersonSet(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public PersonSet() {
    }

    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", lastFetchedFromDB=" + lastFetchedFromDB +
                '}';
    }

    @Override
    public int compareTo(PersonSet o) {
        return this.id - o.id; // sort by id
    }
}
