package comparator.numbers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class NumberLastDigitSortingWithComparator {
    public static void main(String[] args) {

        Comparator<Integer> lastDigitComparator = (Integer o1, Integer o2) -> {
            if (o1%10 > o2%10) {
                return 1;
            } else {
                return -1;
            }
        };


        List<Integer> numList = new ArrayList<>();
        numList.add(11);
        numList.add(43);
        numList.add(19);
        numList.add(122);
        numList.add(13);

        Collections.sort(numList, lastDigitComparator);

        System.out.println(numList);
    }
}
