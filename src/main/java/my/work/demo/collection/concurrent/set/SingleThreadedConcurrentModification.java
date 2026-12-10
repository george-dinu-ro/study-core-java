package my.work.demo.collection.concurrent.set;

import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

public class SingleThreadedConcurrentModification {

    static void main() {
        var data = List.of("a", "b", "c", "d", "e");

        addElementFailFast(data);
        removeElementFailFast(data);

        addElementFailSafe(data);
        removeElementFailSafe(data);
    }

    private static void addElementFailFast(List<String> data) {
        var set = new HashSet<>(data);

        System.out.println("Add element fail fast");
        System.out.println("Original set: " + set);

        var iterator = set.iterator();

        try {
            while (iterator.hasNext()) {
                var crtElement = iterator.next();
                System.out.println("Current element: " + crtElement);

                if (crtElement.equals("c")) {
                    set.add("z");
                }
            }
        } catch (RuntimeException e) {
            System.out.println(e.getClass().getName());
        }

        System.out.println("Modified set: " + set);
        System.out.println();
    }

    private static void removeElementFailFast(List<String> data) {
        var set = new HashSet<>(data);

        System.out.println("Remove element fail fast");
        System.out.println("Original set: " + set);

        var iterator = set.iterator();

        try {
            while (iterator.hasNext()) {
                var crtElement = iterator.next();
                System.out.println("Current element: " + crtElement);

                if (crtElement.equals("c")) {
                    set.remove(crtElement);
                }
            }
        } catch (RuntimeException e) {
            System.out.println(e.getClass().getName());
        }

        System.out.println("Modified set: " + set);
        System.out.println();
    }

    private static void addElementFailSafe(List<String> data) {
        var set = new CopyOnWriteArraySet<>(data);

        System.out.println("Add element fail safe");
        System.out.println("Original set: " + set);

        var iterator = set.iterator();

        while (iterator.hasNext()) {
            var crtElement = iterator.next();
            System.out.println("Current element: " + crtElement);

            if (crtElement.equals("c")) {
                set.add("z");
            }
        }

        System.out.println("Modified set: " + set);
        System.out.println();
    }

    private static void removeElementFailSafe(List<String> data) {
        var set = new CopyOnWriteArraySet<>(data);

        System.out.println("Remove element fail safe");
        System.out.println("Original set: " + set);

        var iterator = set.iterator();

        while (iterator.hasNext()) {
            var crtElement = iterator.next();
            System.out.println("Current element: " + crtElement);

            if (crtElement.equals("c")) {
                set.remove(crtElement);
            }
        }

        System.out.println("Modified set: " + set);
        System.out.println();
    }

}
