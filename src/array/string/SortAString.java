package array.string;

import java.util.Arrays;

public class SortAString {
    public static void main(String[] args) {
//        String str = "defabca";
//        String sortedStr = sortTheString(str);
//        System.out.println(sortedStr);

        String[] arr = {"banana", "apple", "appla", "cherry", "date"};
        String[] arr1 = sortTheStringArray(arr);
        System.out.println(Arrays.toString(arr1));
    }

    private static String sortTheString(String str) {
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            for (int j = 0; j < charArray.length - i - 1; j++) {
                if (charArray[j] > charArray[j + 1]) {
                    char temp = charArray[j];
                    charArray[j] = charArray[j + 1];
                    charArray[j + 1] = temp;
                }
            }
        }
        return new String(charArray);
    }

    private static String[] sortTheStringArray(String[] arr) {

        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j].compareTo(arr[j + 1]) > 0) {
                    String temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        return arr;

    }

}
