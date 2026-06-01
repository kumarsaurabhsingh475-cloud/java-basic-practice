package array;

import java.util.Arrays;

public class RotateArray {

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        System.out.println(Arrays.toString(rotate(arr)));
        System.out.println(Arrays.toString(rotate(arr)));
    }

    public static int[] rotate(int[] arr) {
        int length = arr.length;
        int temp = arr[length - 1];
        for (int i = arr.length - 1; i > 0; i--) {
            arr[i] = arr[i-1];
        }
        arr[0] = temp;
        return arr;
    }


}
