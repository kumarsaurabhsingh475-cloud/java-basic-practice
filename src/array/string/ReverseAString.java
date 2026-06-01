package array.string;

public class ReverseAString {

    public static void main(String[] args) {
        String str = "Hello";
        String reverse = reverse(str);
        System.out.println(reverse);
    }

    private static String reverse(String str) {
        char[] charArray = str.toCharArray();
        int i = 0;
        int j = charArray.length - 1;
        while (j > i) {
            swap(charArray, i, j);
            j--;
            i++;
        }
        return new String(charArray);
    }


    private static void swap(char[] stringArr, int i, int j) {
        char temp = stringArr[i];
        stringArr[i] = stringArr[j];
        stringArr[j] = temp;
    }

}
