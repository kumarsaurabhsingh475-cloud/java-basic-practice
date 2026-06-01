package collections.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class LimitNumbers {
    public static void main(String[] args) {
        List<Integer> integerList = Arrays.asList(21,32,23,25,429,437,32,23,-24,2);
        // get first 5 numbers --> sum of 5 numbers

        List<Integer> collect = integerList.stream().limit(4).collect(Collectors.toList());
        System.out.println(collect);

        Optional<Integer> reduce = integerList
                .stream()
                .limit(5)
                .reduce((a, b) -> a + b);

        reduce.ifPresent(System.out::println);
    }
}
