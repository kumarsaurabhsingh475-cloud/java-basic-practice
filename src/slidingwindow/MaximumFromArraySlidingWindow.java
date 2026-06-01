package slidingwindow;

import java.util.Arrays;

public class MaximumFromArraySlidingWindow {
    public static void main(String[] args) {
        int[] arr = {4, 3, 2, 0, 5, 9, 1, 0};
        int k = 3;

        int[] maxFromWindow = findMaxFromWindow(arr, k);
        System.out.println(Arrays.toString(maxFromWindow));
    }

    private static int[] findMaxFromWindow(int[] arr, int k) {
        int[] winArray = new int[arr.length - k + 1];
        for (int i = 0; i < arr.length - k + 1; i++) {
            int max = arr[i];
            for (int j = i; j < k + i; j++) {
                if (arr[j] > max) {
                    max = arr[j];
                }
            }
            winArray[i] = max;
        }
        return winArray;
    }
}
