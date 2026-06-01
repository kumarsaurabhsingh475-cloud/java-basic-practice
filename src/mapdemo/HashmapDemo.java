package mapdemo;

import serialization_deseialization.Note;

import java.util.HashMap;
import java.util.Map;

public class HashmapDemo {

    public static void main(String[] args) {
        Map<Integer, Note> map = new HashMap<>();

        map.put(1, new Note("Saurabh", "Spring"));
        map.put(2, new Note("Saurabh", "Spring"));
        map.put(3, new Note("Saurabh", "Spring"));

        System.out.println();

        System.out.println(map.get(1).hashCode());
        System.out.println(map.get(2).hashCode());
        System.out.println(map.get(3).hashCode());

        System.out.println();

        System.out.println(map.get(1).equals(map.get(2)));
        System.out.println(map.get(2).equals(map.get(3)));
        System.out.println(map.get(3).equals(map.get(1)));


        System.out.println();
        System.out.println(map);

    }



}
