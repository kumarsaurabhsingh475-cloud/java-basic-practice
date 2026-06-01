package collections.stream;

import java.util.*;
import java.util.stream.Collectors;

public class FindDuplicateNumbers {
    public static void main(String[] args) {
        List<Integer> integerList = Arrays.asList(21,32,23,-24,25,429,437,32,23,-24,2, 2);
        Set<Integer> duplicateNumber = integerList.stream().filter(e -> Collections.frequency(integerList, e) > 1).collect(Collectors.toSet());
        System.out.println(duplicateNumber);
        System.out.println();
        Set<Integer> integerSet = new HashSet<>();
        Set<Integer> duplicates = integerList.stream().filter(num -> !integerSet.add(num)).collect(Collectors.toSet());
        System.out.println(duplicates);
    }
}
