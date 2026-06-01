import java.lang.reflect.Array;
import java.util.Arrays;

public class RowColMatrix {

    public static void main(String[] args) {

        int[][] metrix = {
                {1,2,3,4},
                {5,6,7,8},
                {9,10,11,12},
                {13,14,15,16}
        };

        int[] ints = searchInMatrix(metrix, 16);

        System.out.println(Arrays.toString(ints));

    }

    static int[] searchInMatrix(int[][] matrix, int target) {

        int row = 0;
        int col = matrix.length - 1;

        while (row < matrix.length && col >= 0) {
            if (matrix[row][col] == target) {
                return new int[] {row, col};
            }
            if (matrix[row][col] < target) {
                row++;
            } else {
                col++;
            }
        }
        return new int[] {-1, -1};
    }

}
