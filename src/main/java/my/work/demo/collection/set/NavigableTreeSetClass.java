package my.work.demo.collection.set;

import java.util.List;
import java.util.TreeSet;

public class NavigableTreeSetClass {
    static void main() {
        var set = new TreeSet<>(List.of(30, 20, 10));
        System.out.println("Set: " + set);
        System.out.println("Ceiling for existing element 20: " + set.ceiling(20));
        System.out.println("Ceiling for not existing element 25: " + set.ceiling(25));
        System.out.println("Floor for existing element 20: " + set.floor(20));
        System.out.println("Floor for not existing element 15: " + set.floor(15));
        System.out.println("Higher for existing element 20: " + set.higher(20));
        System.out.println("Higher for not existing element 25: " + set.higher(25));
        System.out.println("Lower for existing element 20: " + set.lower(20));
        System.out.println("Lower for not existing element 15: " + set.lower(25));
        System.out.println("Ascending sorted: " + set);
        System.out.println("Descending sorted: " + set.descendingSet());
        System.out.println("Poll first: " + set.pollFirst());
        System.out.println("Poll last: " + set.pollLast());
        System.out.println("Remaining set: " + set);
    }

}
