package collections;

import java.util.Dictionary;
import java.util.Enumeration;
import java.util.Map;

public class MapExample {

    public static void main(String[] args) {
        Map<String, Integer> bigMap = Map.ofEntries(
                Map.entry("a", 1),
                Map.entry("b", 2),
                Map.entry("c", 3),
                Map.entry("z", null)
        );
        System.out.println(bigMap);

        Dictionary dictionary = new Dictionary() {
            @Override
            public int size() {
                return 0;
            }

            @Override
            public boolean isEmpty() {
                return false;
            }

            @Override
            public Enumeration keys() {
                return null;
            }

            @Override
            public Enumeration elements() {
                return null;
            }

            @Override
            public Object get(Object key) {
                return null;
            }

            @Override
            public Object put(Object key, Object value) {
                return null;
            }

            @Override
            public Object remove(Object key) {
                return null;
            }
        };
    }
}
