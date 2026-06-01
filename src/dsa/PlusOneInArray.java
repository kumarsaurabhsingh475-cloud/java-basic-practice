package dsa;

import java.util.Arrays;

public class PlusOneInArray {
    public static void main(String[] args) {

        int[] arr = {9, 9, 9, 9, 9, 9};

        int[] arr1 = plusOneUnOptimized(arr);
        System.out.println(Arrays.toString(arr1));

    }

    public static int[] plusOneOptimized(int[] arr) {
        for (int i = arr.length - 1; i >= 0; i--) {
            // 123 -> 124;
            // 199 -> 200;
            // 999 -> 1000;
            if (arr[i] != 9) {
                arr[i]++;
                return arr;
            } else {
                arr[i] = 0;
            }
        }
        int[] newArr = new int[arr.length+1];
        newArr[0] = 1;
        return newArr;
    }

    public static int[] plusOneUnOptimized(int[] arr) {

        long number = 0;

        for (int digit : arr) {
            number = number * 10 + digit;
        }

        System.out.println(number);

        number = number + 1;

        char[] charArray = String.valueOf(number).toCharArray();

        int[] returnArr = new int[charArray.length];

        for (int i = 0; i < charArray.length; i++) {
            returnArr[i] = charArray[i] - '0';
        }


        return returnArr;
    }

}
