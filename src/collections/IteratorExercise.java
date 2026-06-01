package collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class IteratorExercise {

    public static void main(String[] args) {
        FruitSupplier fruitSupplier = new FruitSupplier();
        Collection<String> fruits = fruitSupplier.getFruits();
        for (String next : fruits) {
            System.out.println(next);
        }


        System.out.println();
        System.out.println("Hello".equals("Hello"));

//        List<String> stringList = new ArrayList<>();
//        String s = stringList.get(6);
//        System.out.println(s);

    }

}

class FruitSupplier {

    public Collection<String> getFruits() {
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Mango");
        fruits.add("Banana");
        fruits.add("Guava");
        fruits.add("Apple");
        return fruits;
    }
}