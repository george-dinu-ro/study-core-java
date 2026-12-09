package my.work.demo.collection.map;

import java.util.HashMap;
import java.util.WeakHashMap;

public class WeakHashMapClass {
    static void main() throws InterruptedException {
        hashMap();
        weakHashMap();
    }

    private static void hashMap() throws InterruptedException {
        var key = new Object();

        var map = new HashMap<Object, String>();
        map.put(key, "value");

        System.out.println("Hashmap before remove key reference \n" + map);
        System.out.println();

        key = null;

        System.gc();
        Thread.sleep(2000);

        System.out.println("Hashmap after remove key reference \n" + map);
        System.out.println();
    }

    private static void weakHashMap() throws InterruptedException {
        var key = new Object();

        var map = new WeakHashMap<Object, String>();
        map.put(key, "value");

        System.out.println("WeakHashMap before remove key reference \n" + map);
        System.out.println();

        key = null;

        System.gc();
        Thread.sleep(2000);

        System.out.println("WeakHashMap after remove key reference \n" + map);
        System.out.println();
    }

}
