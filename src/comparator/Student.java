package comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Student {
    int age;
    String name;

    public Student(int age, String name) {
        this.age = age;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{" +
                "age=" + age +
                ", name='" + name + '\'' +
                '}';
    }
}

class StudentTest {
    public static void main(String[] args) {

        List<Student> studentList = new ArrayList<>();
        studentList.add(new Student(28, "Saurabh"));
        studentList.add(new Student(24, "Anand"));
        studentList.add(new Student(26, "Shresth"));
        studentList.add(new Student(22, "Chandrika"));

        Collections.sort(studentList, new StudentAgeComparator());
        for (Student student : studentList) {
            System.out.println(student);
        }
    }
}

class StudentAgeComparator implements Comparator<Student> {
        @Override
        public int compare(Student o1, Student o2) {
            if (o1.age > o2.age) {
                return 1;
            } else {
                return -1;
            }
        }
    ;
}