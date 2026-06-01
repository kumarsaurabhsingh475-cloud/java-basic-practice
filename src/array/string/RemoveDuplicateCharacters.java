package array.string;

import java.util.ArrayList;
import java.util.List;

public class RemoveDuplicateCharacters {

    public static void main(String[] args) {
        String str = "aabsd";
        String uniqueCharacter = removeDuplicateChar(str);
//        System.out.println(uniqueCharacter);
        String s = removeDuplicates(str);
        System.out.println(s);
    }

    static String removeDuplicateChar(String string) {
        char[] chars = string.toLowerCase().toCharArray();
        List<Character> characters = new ArrayList<>();
        for (Character character : chars) {
            if (!characters.contains(character)) {
                characters.add(character);
            }
        }
        StringBuilder sb = new StringBuilder();
        for (char ch : characters){
            sb.append(ch);
        }
        return new String(sb);
    }

    static String removeDuplicates(String string) {
        return string.chars().distinct().collect(
                StringBuilder::new,
                StringBuilder::appendCodePoint,
                StringBuilder::append
        ).toString();
    }

}
