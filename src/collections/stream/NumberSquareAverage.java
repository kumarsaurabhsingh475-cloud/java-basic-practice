package collections.stream;

import java.util.Arrays;
import java.util.List;

public class NumberSquareAverage {
    public static void main(String[] args) {
        List<Integer> integerList = Arrays.asList(1,2,3,4,5);
        // 1, 4, 9, 16, 25
        // 16, 25 (greater than 10)
        // average of 16 and 25
        double asDouble = integerList
                .stream()
                .map(e -> e * e)
                .filter(e -> e > 10)
                .mapToInt(e -> e)
                .average()
                .getAsDouble();


        System.out.println(asDouble);


    }
}
