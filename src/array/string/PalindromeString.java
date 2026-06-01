package array.string;

public class PalindromeString {

    public static void main(String[] args) {
        int num = 12345321;
        String str = String.valueOf(num);
        boolean palindrome = isPalindrome(str);
        System.out.println(palindrome);
    }

    static boolean isPalindrome(String str) {
        if (str == null) {
            return false;
        }
        char[] charArray = str.toLowerCase().toCharArray();
        int start = 0;
        int end = charArray.length - 1;
        while (start < end) {
            if (charArray[start] == charArray[end]) {
                start++;
                end--;
            } else {
                return false;
            }
        }
        return true;
    }
}
