package collections;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;

public class MapVsFlatMapExample {

    public static void main(String[] args) {

        Stream<List<Integer>> integerListStream = Stream.of(
                Arrays.asList(1, 2),
                Arrays.asList(3, 4),
                Arrays.asList(5, 0)
        );

        Stream<Integer> integerStream = integerListStream.flatMap(i -> i.stream()).sorted();

        integerStream.forEach(System.out::println);

    }

}
