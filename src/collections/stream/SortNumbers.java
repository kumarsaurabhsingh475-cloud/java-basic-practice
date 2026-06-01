package collections.stream;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class SortNumbers {
    public static void main(String[] args) {
        List<Integer> integerList = Arrays.asList(21,32,23,25,429,437,32,23,-24,2);
        List<Integer> sorted = integerList
                .stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println(sorted);

        List<Integer> reverse = integerList
                .stream()
                .sorted(Collections.reverseOrder())
                .collect(Collectors.toList());
        System.out.println(reverse);

    }
}
