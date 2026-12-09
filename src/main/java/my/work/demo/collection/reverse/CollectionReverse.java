package my.work.demo.collection.reverse;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class CollectionReverse {
    static void main() {
        var list = new ArrayList<>(Arrays.asList("c", "d", "a", "e", "b"));
        System.out.println("Original list: " + list);

        Collections.reverse(list);
        System.out.println("Reversed list: " + list);
    }
}
