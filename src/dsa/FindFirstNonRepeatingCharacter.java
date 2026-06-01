package dsa;

import java.util.HashMap;
import java.util.Map;

public class FindFirstNonRepeatingCharacter {

    public static void main(String[] args) {
        String str = "developer";
        char firstNonRepeatingCharacter = findFirstNonRepeatingCharacter(str);
//        char f = findNonRepeatingV2(str);
        Map<Character, Integer> characterIntegerMap = frequencyCount(str);
        System.out.println(characterIntegerMap);
//        System.out.println(f);
    }

    public static char findFirstNonRepeatingCharacter(String str) {
        char[] charArray = str.toCharArray();

        for (int i = 0; i < charArray.length; i++) {
            boolean isRepeating = false;
            for (int j = i; j < charArray.length; j++) {

                if (i != j && charArray[i] == charArray[j]) {
                    isRepeating = true;
                    break;
                }

            }
            if (!isRepeating) {
                return charArray[i];
            }
        }
        return 0;
    }

    public static char findNonRepeatingV2(String string) {

        Map<Character, Integer> freqCount = new HashMap<>();

        for (char c : string.toCharArray()) {
            freqCount.put(c, freqCount.getOrDefault(c, 0) + 1);
        }

        for (char c : string.toCharArray()) {
            if (freqCount.get(c) == 1) {
                return c;
            }
        }

        return 0;
    }


    public static Map<Character, Integer> frequencyCount(String string) {
        Map<Character, Integer> freqCount = new HashMap<>();
        for (char c : string.toCharArray()) {
            freqCount.put(c, freqCount.getOrDefault(c, 0) + 1);
        }
        return freqCount;
    }

}
