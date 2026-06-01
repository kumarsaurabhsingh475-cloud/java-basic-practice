package array;

import java.util.Arrays;

public class FindMaximumInTheArray {
    public static void main(String[] args) {
        int[] arr = {10, 11, 7, 5, 8, 88, 3, 2};
        int max = findMax(arr);
        System.out.println(max);
        System.out.println(Arrays.toString(arr));
        swap(arr, 1, 5);
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(arr));
        reverse(arr);
        System.out.println(Arrays.toString(arr));
    }

    private static int findMax(int[] arr) {
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (max < arr[i])
                max = arr[i];
        }
        return max;
    }

    private static void swap(int[] arr, int index1, int index2) {
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }

    private static void reverse(int[] arr ) {

        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            swap(arr, start, end);
            start++;
            end--;
        }
    }

    public static void sortTheArray(int[] arr) {

    }

}
