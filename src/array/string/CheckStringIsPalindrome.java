package array.string;

public class CheckStringIsPalindrome {

    public static void main(String[] args) {
        String str = "abahba";
//        String rev = reverseTheString(str);
        if (isPalindrome(str)) {
            System.out.println("Given string '"+ str + "' is palindrome");
        } else {
            System.out.println("Not palindrome");
        }
    }

    private static String reverseTheString(String str) {
        char[] charArray = str.toLowerCase().toCharArray();
        int i = 0;
        int j = charArray.length - 1;
        while (i < j) {
            char ch = charArray[i];
            charArray[i] = charArray[j];
            charArray[j] = ch;
            i++;
            j--;
        }
        return new String(charArray);
    }

    private static boolean isPalindrome(String str) {
        char[] charArray = str.toLowerCase().toCharArray();
        int i = 0;
        int j = charArray.length - 1;
        while (i < j) {
            if (charArray[i] != charArray[j]) {
                return false;

            }
            i++;
            j--;
        }
        return true;
    }



}
