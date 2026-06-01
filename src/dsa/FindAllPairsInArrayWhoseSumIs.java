package dsa;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FindAllPairsInArrayWhoseSumIs {

    public static void main(String[] args) {
        int target = 10;
        int[] arr = {5, 4, 3, 6, 5, 7, 3};
        findPairOfTargetV2(arr, target);
    }

    public static List<List<Integer>> findPairOfTarget(int[] arr, int target) {

        List<List<Integer>> listList = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    listList.add(List.of(arr[i], arr[j]));
                }
            }
        }

        System.out.println(listList);
        return listList;
    }

    public static Set<List<Integer>> findPairOfTargetV2(int[] arr, int target) {
        Set<List<Integer>> pairs = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    pairs.add(List.of(Math.min(arr[i], arr[j]), Math.max(arr[i], arr[j])));
                }
            }
        }

        System.out.println(pairs);
        return pairs;
    }

    /*
    *  select distinct salary from employee e1 where 3-1  (select s
    *
    * */

}
