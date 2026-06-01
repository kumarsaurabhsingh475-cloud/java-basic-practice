package collections.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class AvgOfNumbers {
    public static void main(String[] args) {
        List<Integer> integerList = Arrays.asList(1,2,3,4,5);
        double asDouble = integerList
                .stream()
                .mapToInt(e -> e)
                .average()
                .getAsDouble();
        System.out.println("Average is : "+ asDouble);
    }
}
