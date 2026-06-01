package dsa.linearsearch;

import java.util.ArrayList;
import java.util.List;

public class FindTheNumbersWithEvenNumberDigits {

    public static void main(String[] args) {
        int[] arr = {1, 534, 53, 56, 6, 332, 111111};
//        int countOfNumbers = findCountOfNumbers(arr);

        List<Integer> evenDigitsNumbers = findEvenDigitsNumbers(arr);

        System.out.println(evenDigitsNumbers);
    }

    private static List<Integer> findEvenDigitsNumbers(int[] arr) {
        List<Integer> integers = new ArrayList<>();
        for (int num : arr) {
            int count = count(num);
            if (count % 2 == 0) {
                integers.add(num);
            }
        }
        return integers;
    }

    private static int findCountOfNumbers(int[] arr) {
        int evenNumberOfDigits = 0;
        for (int num : arr) {
            int count = count(num);
            if (count % 2 == 0) {
                evenNumberOfDigits++;
            }
        }
        return evenNumberOfDigits;
    }

    private static int count(int num) {
        int count = 0;
        while (num > 0) {
            count++;
            num = num / 10;
        }
        return count;
    }
}