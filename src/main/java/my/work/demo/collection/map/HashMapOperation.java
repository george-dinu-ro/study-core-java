package my.work.demo.collection.map;

import java.util.HashMap;
import java.util.Map;

public class HashMapOperation {

    static void main() {
        addElement();
        updateElement();
        removeElementByKey();
        removeElementByKeyAndValue();
    }

    private static void addElement() {
        System.out.println("Add element");
        var map = getMap();
        map.put(4, "four");
        System.out.println(map);
    }

    private static void updateElement() {
        System.out.println("Update element");
        var map = getMap();
        map.put(20, "twenty*");
        System.out.println(map);
    }

    private static void removeElementByKey() {
        System.out.println("Remove element by key");
        var map = getMap();
        map.remove(20);
        System.out.println(map);
    }

    private static void removeElementByKeyAndValue() {
        System.out.println("Remove element by key and value");
        var map = getMap();
        map.remove(20, "twenty");
        System.out.println(map);
    }

    private static Map<Integer, String> getMap() {
        return new HashMap<>(Map.of(10, "ten", 20, "twenty", 30, "thirty"));
    }

}
