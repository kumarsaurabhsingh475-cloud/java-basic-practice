package anagram;

import java.util.*;

public class GroupAnagram {

    public static void main(String[] args) {
        String[] strArr = {"act","pots","tops","cat","stop", "tah", "psto", "hat", "anf", "mcd", "dca"};

        List<List<String>> lists = groupedAnagram(strArr);

        System.out.println(lists);


    }

    private static List<List<String>> groupedAnagram(String[] arr) {

        Map<String, List<String>> map = new HashMap<>();

        for (String string : arr) {
            char[] charArr = string.toCharArray();
            Arrays.sort(charArr);
            String key = Arrays.toString(charArr);

            if (map.containsKey(key)) {
                map.get(key).add(string);
            } else {
                ArrayList<String> arrayList = new ArrayList<>();
                arrayList.add(string);
                map.put(key, arrayList);
            }
        }
        return new ArrayList<>(map.values());
    }


}
