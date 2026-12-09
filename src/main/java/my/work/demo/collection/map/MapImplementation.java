package my.work.demo.collection.map;

import java.util.*;

public class MapImplementation {

    static void main() {
        var hashMap = new HashMap<Integer, String>();
        var linkedHashMap = new LinkedHashMap<Integer, String>();
        var treeMap = new TreeMap<Integer, String>();

        populateMap(hashMap);
        populateMap(linkedHashMap);
        populateMap(treeMap);

        System.out.println("HashMap: \n" + hashMap);
        System.out.println("LinkedHashMap: \n" + linkedHashMap);
        System.out.println("TreeMap: \n" + treeMap);
    }

    private static void populateMap(Map<Integer, String> map) {
        List.of(
                        Map.entry(40, "forty"),
                        Map.entry(20, "twenty"),
                        Map.entry(50, "fifty"),
                        Map.entry(30, "thirty"),
                        Map.entry(10, "ten"))
                .forEach(entry -> map.put(entry.getKey(), entry.getValue()));
    }

}
