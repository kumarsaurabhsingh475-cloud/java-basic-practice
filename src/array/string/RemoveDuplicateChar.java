package array.string;

import java.util.ArrayList;
import java.util.List;

public class RemoveDuplicateChar {

    public static void main(String[] args) {
        String str = "aabcdc";
        String charRemoved = removeDuplicate(str);
        System.out.println(charRemoved);
    }

    private static String removeDuplicate(String str) {
        char[] chars = str.toLowerCase().toCharArray();
        List<Character> characterList = new ArrayList<>();
        for (Character character : chars) {
            if (!characterList.contains(character)) {
                characterList.add(character);
            }
        }
        StringBuilder sb = new StringBuilder();
        for (Character character : characterList) {
            sb.append(character);
        }
        return new String(sb);
    }
}
