package collections.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class SumOfNumbers {
    public static void main(String[] args) {
        List<Integer> integerList = Arrays.asList(1,2,3,4,5);
        Optional<Integer> sum = integerList
                .stream()
                .reduce((a,b) -> a + b);
        System.out.println("Sum of all these numbers = " + sum.get());
    }
}
