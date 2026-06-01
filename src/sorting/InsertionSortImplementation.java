package sorting;

import java.util.Arrays;

public class InsertionSortImplementation {

    // rule is either the array will start from 0 or from 1
    public static void main(String[] args) {
        int[] arr = {5,4,3,1,2};
        int[] arr1 = insertionSort(arr);
        System.out.println(Arrays.toString(arr1));
    }

    public static int[] insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            for (int j = i; j > 0; j--) {
                if (arr[j - 1] > arr[j]) {
                   swap(arr, j-1, j);
                } else {
                    break;
                }
            }
        }
        return arr;
    }

    private static void swap(int[] arr, int index1, int index2) {
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }

}
