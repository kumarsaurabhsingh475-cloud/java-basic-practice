package array;

import java.util.*;

public class RemoveDuplicatesFromSortedArray {


    public static void main(String[] args) {
        int[] arr = {-20, 100, 100, 100, 100};

//        int[] ints = removedDuplicateFromSortedArray(arr);

        int[] ints1 = removeDuplicates(arr);

        System.out.println(Arrays.toString(ints1));

//        System.out.println(Arrays.toString(ints));

    }

    // two pointer approach
    public static int[] removeDuplicates(int[] arr) {
        if (arr.length == 0) {
            return new int[0];
        }
        int j = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[j]) {
                j++;
                arr[j] = arr[i];
            }
        }
        return Arrays.copyOfRange(arr, 0, j+1);
    }

    // brute force approach
    public static int[] removedDuplicateFromSortedArray(int[] arr) {
//        Set<Integer> set = new HashSet<>();
        Set<Integer> set = new TreeSet<>(); // so that order should be retained

        for (int i = 0; i < arr.length; i++) {
            set.add(arr[i]);
        }

        int[] distinctArray = new int[set.size()];

       int i = 0;
       for (Integer number : set) {
           distinctArray[i] = number;
           i++;
       }

        return distinctArray;
    }

}
