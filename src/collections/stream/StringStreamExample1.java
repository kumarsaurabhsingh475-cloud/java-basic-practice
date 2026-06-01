package collections.stream;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StringStreamExample1 {

    /*
    * String str = "Test Java With Java 8";
    * Check if there is any duplicate word inside the string using Stream API.
    * */

    public static void main(String[] args) {
        String str = "Test Java With Saurabh Java Java Java Java Java 8 Test Saurabh 8";

        String[] stringArr = str.split("\\s+");

        // Brute force approach
//        for (int i = 0; i < stringArr.length; i++) {
//            for (int j = i + 1; j < stringArr.length; j++) {
//                if (stringArr[i].equals(stringArr[j])) {
//                    System.out.println("Duplicate word found :" + stringArr[i] + i);
//                }
//            }
//        }

//        Set<String>  collect = Arrays.stream(stringArr)
//                .map(String::toLowerCase)
//                .collect(Collectors.groupingBy(s -> s, Collectors.counting()))
//                .entrySet()
//                .stream()
//                .filter(word -> word.getValue() > 1)
//                .map(Map.Entry::getKey)
//                .collect(Collectors.toSet());

//        System.out.println("Duplicate Words : " + collect);




//        List<String> stringList = List.of(stringArr);

//        Set<String> duplicateValues = stringList
//                .stream()
//                .collect(Collectors.groupingBy(word -> word, Collectors.counting()))
//                .entrySet()
//                .stream()
//                .filter(e -> e.getValue() > 1)
//                .map(Map.Entry::getKey)
//                .collect(Collectors.toSet());
//
//        Set<String> duplicates = Arrays.stream(str.split("\\s+")).filter(word -> Collections.frequency(Arrays.asList(str.split("\\s+")), word) > 1).collect(Collectors.toSet());


        // Wrong way
//        for (int i = 0; i < stringList.size(); i++) {
//            for (int j = i+1; j < stringList.size(); j++) {
//                if (Objects.equals(stringList.get(i), stringList.get(j))) {
//                    System.out.println(stringList.get(i));
//                }
//            }
//        }





    }

}
