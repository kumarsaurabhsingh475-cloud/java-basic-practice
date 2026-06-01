package array.two_dimension;

import java.util.*;

public class BlockedCells {
    public static List<Integer> getBlockedData(int[][] matrix, List<int[]> blockedIndexes) {
        List<Integer> blockedData = new ArrayList<>();
        for (int[] index : blockedIndexes) {
            int row = index[0];
            int col = index[1];
            if (row >= 0 && row < matrix.length && col >= 0 && col < matrix[0].length) {
                blockedData.add(matrix[row][col]);
            }
        }
        return blockedData;
    }

    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        List<int[]> blocked = Arrays.asList(new int[]{0,1}, new int[]{2,2});
        System.out.println(getBlockedData(matrix, blocked)); // Output: [2, 9]
    }
}