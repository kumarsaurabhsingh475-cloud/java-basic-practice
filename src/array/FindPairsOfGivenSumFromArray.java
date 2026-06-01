package array;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FindPairsOfGivenSumFromArray {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9};
        int sum = 11;

        Set<List<Integer>> lists = pairsOfSum(arr, sum);
        System.out.println(lists);
    }

    private static Set<List<Integer>> pairsOfSum(int[] arr, int sum) {

        int length = arr.length;

        if (length < 2) {
            return new HashSet<>();
        }

        Set<List<Integer>> unique = new HashSet<>();
        for (int i = 0; i < arr.length; i++) {
            for (int j = 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == sum) {
                    unique.add(List.of(Integer.min(arr[i], arr[j]), Integer.max(arr[i], arr[j])));
                }
            }
        }

        return unique;

    }

}
