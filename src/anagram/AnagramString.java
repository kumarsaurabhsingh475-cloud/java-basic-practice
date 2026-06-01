package anagram;

import java.util.Arrays;

public class AnagramString {

    public static void main(String[] args) {

        String s1 = "LISTEN";
        String s2 = "SILENT";

        boolean anagram = isAnagram(s1, s2);

        System.out.println(anagram);


    }

    private static boolean isAnagram(String str1, String str2) {

        String s1 = str1.replaceAll("\\s", "");
        String s2 = str2.replaceAll("\\s", "");

        if (s1.length() != s2.length()) {
            return false;
        }

        char[] charArrayS1 = s1.toLowerCase().toCharArray();
        char[] charArrayS2 = s2.toLowerCase().toCharArray();

        Arrays.sort(charArrayS1);
        Arrays.sort(charArrayS2);

        // why below is correct
        if (Arrays.equals(charArrayS1, charArrayS2)) {
            return true;
        }

        return false;
    }

}
