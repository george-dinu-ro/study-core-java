package my.work.demo.collection.list;

import java.util.ArrayList;
import java.util.List;

public class ListIteratorClass {

    static void main() {
        var list = new ArrayList<>(List.of("a", "b", "c", "d", "e"));

        iterateForward(list);
        iterateBackward(list);
    }

    private static void iterateForward(List<String> list) {
        var iterator = list.listIterator();

        System.out.println("Forward iteration");

        while (iterator.hasNext()) {
            System.out.printf("%s ", iterator.next());
        }

        System.out.println();
    }

    private static void iterateBackward(ArrayList<String> list) {
        var iterator = list.listIterator(list.size());

        System.out.println("Backward iteration");

        while (iterator.hasPrevious()) {
            System.out.printf("%s ", iterator.previous());
        }

        System.out.println();
    }

}
