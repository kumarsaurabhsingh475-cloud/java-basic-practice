package array.string;

public class StringReverse {
    public static void main(String[] args) {
        String abc = "1aabc";

        abc.hashCode();
        String reversedString = reverse(abc);
        System.out.println(reversedString);
    }

    private static String reverse(String string) {
        if (string == null) {
            return null;
        }
        char[] chars = string.toLowerCase().toCharArray();
        int start = 0;
        int end = chars.length - 1;

        while (start < end) {
            swap(chars, start, end);
            start++;
            end--;
        }
        return new String(chars);

    }

    private static void swap(char[] arr, int start, int end) {
        char temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;
    }
}
