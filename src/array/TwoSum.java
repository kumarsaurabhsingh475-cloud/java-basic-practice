package array;

import java.util.Arrays;

public class TwoSum {

    public static void main(String[] args) {
        int[] arr1 = {2,7,11,15}; //9
        int[] arr2 = {3,2,4}; //6
        int[] arr3 = {3,3}; //6

        int[] ints = twoSum(arr3, 6);
        System.out.println(Arrays.toString(ints));
    }

    public static int[] twoSum(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            for(int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{};
    }

}
