import java.util.Arrays;

public class SearchIn2DArrays {

    public static void main(String[] args) {

        int[][] twoDArray = {
                {11, 300, 5},
                {1, 43, 5, 6},
                {54, -200, 4, 87},
                {9, 15, 75},
                {20, -70, 30, -99, 80}
        };

        findPositionOfTarget(twoDArray, 5);

        int min = findMin(twoDArray);
        System.out.println("Maximum number : " + min);

        int max = findMax(twoDArray);
        System.out.println("Maximum number : " + max);

        countEvenNumber(twoDArray);

        int theMaxWealth = findTheMaxWealth(twoDArray);
        System.out.println("Maximum wealth of the person is: " + theMaxWealth);
    }

    static void findPositionOfTarget(int[][] arr, int target) {
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                if (arr[row][col] == target) {
                    System.out.println(Arrays.toString(new int[]{row, col}));
                }
            }
        }
    }

    static int findMin(int[][] arr) {
        int minNum = arr[0][0];
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                if (arr[row][col] < minNum) {
                    minNum = arr[row][col];
                }
            }
        }
        return minNum;
    }

    static int findMax(int[][] arr) {
        int ansMax = arr[0][0];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] > ansMax) {
                    ansMax = arr[i][j];
                }
            }
        }
        return ansMax;
    }

    static void countEvenNumber(int[][] arr) {
        int evenNumberCount = 0;
        int oddNumberCount = 0;
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                if (arr[row][col]%2 ==1) {
                    evenNumberCount++;
                } else {
                    oddNumberCount++;
                }
            }
        }
        System.out.println("Total even nos: " + evenNumberCount);
        System.out.println("Total odd nos: " + oddNumberCount);
    }

    static int findTheMaxWealth(int[][] arr) {
        int maxWealthOfPerson = 0;
        int richestPersonIndex = -1;

        for (int person = 0; person < arr.length; person++) {
            int currentWealth = 0;
            for (int account = 0; account < arr[person].length; account++) {
                currentWealth += arr[person][account];
            }
            if (currentWealth > maxWealthOfPerson) {
                maxWealthOfPerson = currentWealth;
                richestPersonIndex = person;
            }

        }
        return richestPersonIndex;
    }



}
