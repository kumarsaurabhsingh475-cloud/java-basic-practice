package slidingwindow;

import java.util.Arrays;

public class SlidingWindowProblem1 {

    public static void main(String[] args) {
        int[] arr = {4, 3, 2, 0, 5, 9, 1, 0};
//        int[] arr2 = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;

        int[] maxFromWindow = findMaxFromWindow(arr, k);
        System.out.println(Arrays.toString(maxFromWindow));
    }

    private static int[] findMaxFromWindow(int[] arr, int k) {
        int n = arr.length;
        int[] result = new int[n-k+1];
        for (int i = 0; i < n-k+1; i++) {
            int max = arr[i];
            for (int j = i; j < i+k; j++) {
                if (arr[j] > max) {
                    max = arr[j];
                }
            }
            result[i] = max;
        }
        return result;
    }


}
