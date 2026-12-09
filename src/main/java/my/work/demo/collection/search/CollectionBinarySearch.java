package my.work.demo.collection.search;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class CollectionBinarySearch {
    static void main() {
        var list = new ArrayList<>(Arrays.asList("c", "d", "a", "e", "b"));
        Collections.sort(list);
        System.out.println("Sorted list: " + list);
        System.out.println("Index of c: " + Collections.binarySearch(list, "c"));
        System.out.println("Index of z: " + Collections.binarySearch(list, "z"));
    }
}
