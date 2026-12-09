package my.work.demo.collection.set;

import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

public class TreeSetClass {

    static void main() {
        var list = List.of("ddddd", "c", "bbbb", "ee", "aaa");

        defaultOrderSorting(list);
        ascendingOrderSorting(list);
        descendingOrderSorting(list);
        byLengthAscendingOrder(list);
        byLengthDescendingOrder(list);
    }

    private static void defaultOrderSorting(List<String> list) {
        var set = new TreeSet<>(list);

        System.out.println("Default order sorting");
        System.out.println(set);
        System.out.println();
    }

    private static void ascendingOrderSorting(List<String> list) {
        var set = new TreeSet<String>(Comparator.naturalOrder());
        set.addAll(list);

        System.out.println("Ascending order sorting");
        System.out.println(set);
        System.out.println();
    }

    private static void descendingOrderSorting(List<String> list) {
        var set = new TreeSet<String>(Comparator.reverseOrder());
        set.addAll(list);

        System.out.println("Descending order sorting");
        System.out.println(set);
        System.out.println();
    }

    private static void byLengthAscendingOrder(List<String> list) {
        var comparator = Comparator
                .comparingInt(String::length)
                .thenComparing(Comparator.naturalOrder());
        var set = new TreeSet<>(comparator);
        set.addAll(list);

        System.out.println("By length ascending order sorting");
        System.out.println(set);
        System.out.println();
    }

    private static void byLengthDescendingOrder(List<String> list) {
        var set = new TreeSet<>(Comparator.comparingInt(String::length).reversed());
        set.addAll(list);

        System.out.println("By length descending order sorting");
        System.out.println(set);
        System.out.println();
    }

}
