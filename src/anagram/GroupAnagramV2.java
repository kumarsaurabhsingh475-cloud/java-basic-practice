package anagram;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class GroupAnagramV2  {

    public static void main(String[] args) {

        String[] strArr = {"act","pots","tops","cat","stop", "tah", "psto", "hat", "anf", "mcd", "dca"};

        HashMap<String, List<String>> map = new HashMap<>();

        for (String str : strArr) {
            int[] count = new int[26];
            for (char c : str.toCharArray()) {
                count[c - 'a']++;
            }
            StringBuilder sb = new StringBuilder();
            for (int i : count) {
                sb.append("$");
                sb.append(i);
            }
            String key = sb.toString();
            System.out.println();
            System.out.println(key);
            System.out.println();
            System.out.println(str);

            if (map.containsKey(key)) {
                map.get(key).add(str);
            } else {
                List<String> stringList = new ArrayList<>();

            }


        }
    }
}
