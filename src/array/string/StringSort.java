package array.string;

public class StringSort {
    public static void main(String[] args) {
        String str = "dcba";
        String sortedString = sortString(str);
        System.out.println(sortedString);
    }

    static String sortString(String str) {
        if (str == null) {
            return null;
        }
        char[] charArray = str.toLowerCase().toCharArray();
        for (int i = 0; i < charArray.length - 1; i++) {
            for (int j = 0; j < charArray.length - 1 - i; j++) {
                if (charArray[j] > charArray[j + 1]) {
                    swap(charArray, j, j + 1);
                }
            }
        }
        return new String(charArray);
    }

    private static void swap(char[] arr, int start, int end) {
        char temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;
    }
}
