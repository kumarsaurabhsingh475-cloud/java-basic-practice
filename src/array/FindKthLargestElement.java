package array;

import java.util.Arrays;
import java.util.PriorityQueue;

public class FindKthLargestElement {

    public static void main(String[] args) {
        int[] arr = {100,200,300,400,5,6,700,8,9};
        int k= 5;
        int i = kthLargestMinHeap(arr, k);
        System.out.println(i);
    }

    private static int kthLargestMinHeap(int[] arr, int k) {
        if (arr.length < k) {
            throw new IllegalArgumentException("Array size is smaller than k");
        }

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : arr) {
            minHeap.add(num);
            if (minHeap.size() > k) {
                minHeap.poll(); // removes the smallest
            }
        }

        return minHeap.peek(); // it will never throw NPE because we have already introduced the exception above.
    }

    public static int kthLargestBruteforce(int[] arr, int k) {
        if (arr.length < k) {
            return 0;
        }
        Arrays.sort(arr);
        return arr[arr.length - k];
    }

}
