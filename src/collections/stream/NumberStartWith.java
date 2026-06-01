package collections.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class NumberStartWith {
    public static void main(String[] args) {
        List<Integer> integerList = Arrays.asList(21,32,23,-24,25,429,437,2);

        List<Integer> collect = integerList.stream()
                .map(e -> String.valueOf(e))
                .filter(e -> e.startsWith("2") || e.startsWith("-2"))
                .map(Integer::valueOf)
                .collect(Collectors.toList());

        System.out.println(collect);
    }
}
