package comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class StringLengthComparator {
    public static void main(String[] args) {
        Comparator<String> stringLengthComparator = new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                if (o1.length() > o2.length()) {
                    return 1;
                } else {
                    return -1;
                }
            }
        };

        List<String> stringList = new ArrayList<>();

        stringList.add("Hello");
        stringList.add("How are you ?");
        stringList.add("Kya hal hai.");
        stringList.add("Sab thik to hai na ?");
        stringList.add("Hello Kaise ho ?");
        stringList.add("thik");

        Collections.sort(stringList, stringLengthComparator);

        System.out.println(stringList);

    }
}
