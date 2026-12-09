package my.work.demo.collection.sort;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class CollectionSortClass {
    static void main() {
        var list = new ArrayList<>(Arrays.asList(null, "c", "d", null, "a", "e", "b"));
        System.out.println("Before sort: " + list);

        list.sort(Comparator.nullsLast(Comparator.naturalOrder()));
        System.out.println("After sort: " + list);
    }

}
