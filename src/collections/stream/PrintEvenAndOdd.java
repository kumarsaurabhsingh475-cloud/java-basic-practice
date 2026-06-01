package collections.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class PrintEvenAndOdd {
    public static void main(String[] args) {
        List<Integer> integerList = Arrays.asList(1,2,3,4,5,9,7);

        List<Integer> evenNumberList = integerList.stream().filter(num -> num % 2 == 0).collect(Collectors.toList());

        List<Integer> oddNumberList = integerList.stream().filter(num -> num % 2 != 0).collect(Collectors.toList());

        System.out.println(evenNumberList);
        System.out.println(oddNumberList);



    }
}
