package sorting;

import java.util.Arrays;

public class BubbleSortImplementation {
    public static void main(String[] args) {
        int[] arr = {3,1,5,4,2};
        int[] arr1 = bubbleSort(arr);
        System.out.println(Arrays.toString(arr1));
    }

    private static int[] bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 1; j < arr.length - i; j++) {
                if (arr[j] < arr[j-1]) {
                    int temp = arr[j-1];
                    arr[j-1] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        return arr;
    }

}
