package my.work.demo.collection.map;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

public class IdentityHashMapClass {

    static void main() {
        populateMap(new HashMap<>());
        populateMap(new IdentityHashMap<>());
    }

    private static void populateMap(Map<Integer, String> map) {
        map.put(new Integer(1), "one");
        map.put(new Integer(1), "one*");

        System.out.println(map.getClass().getName());
        System.out.println(map);
        System.out.println();
    }

}
