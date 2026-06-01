package collections.set_example;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetExample1 {
    public static void main(String[] args) {
        Set<String> stringSet = new HashSet<>();
        stringSet.add("Saurabh");
        stringSet.add("Arvind");
        stringSet.add("Anurag");
        stringSet.add("Anurag");


        stringSet.add("Arvind");
//
//        System.out.println(stringSet);
//        stringSet.add("Saurabh");
//
//        System.out.println(stringSet);

        PersonSet p1 = new PersonSet(1, "Saurabh");
        PersonSet p2 = new PersonSet(2, "Saurabh");
        PersonSet p3 = new PersonSet(3, "Arvind");

        Set<PersonSet> personSet = new TreeSet<>();
        personSet.add(p1);
        personSet.add(p2);
        personSet.add(p3);
        System.out.println(personSet);

    }
}
