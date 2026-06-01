package collections.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MinAndMinNumber {

    public static void main(String[] args) {
        List<Integer> integerList = Arrays.asList(21,32,23,25,429,437,32,23,-24,2);

        Integer maximumNumber = integerList.stream().max(Comparator.comparing(Integer::valueOf)).get();
        System.out.println(maximumNumber);


        Integer minNumber = integerList.stream().min(Comparator.comparing(Integer::valueOf)).get();
        System.out.println(minNumber);

    }
}
