package my.work.demo.collection.concurrent.list;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class SingleThreadedConcurrentModification {

    static void main() {
        var data = List.of(10, 20, 30, 40, 50);

        addElementFailFast(data);
        removeElementFailFast(data);

        addElementFailSafe(data);
        removeElementFailSafe(data);
    }

    private static void addElementFailFast(List<Integer> data) {
        var list = new ArrayList<>(data);

        System.out.println("Add element fail fast");
        System.out.println("Original list: " + list);

        var iterator = list.iterator();

        try {
            while (iterator.hasNext()) {
                var crtElement = iterator.next();
                System.out.println("Current element: " + crtElement);

                if (crtElement.equals(30)) {
                    list.add(100);
                }
            }
        } catch (RuntimeException e) {
            System.out.println(e.getClass().getName());
        }

        System.out.println("Modified list: " + list);
        System.out.println();
    }

    private static void removeElementFailFast(List<Integer> data) {
        var list = new ArrayList<>(data);
        var iterator = list.iterator();

        System.out.println("Remove element fail fast");
        System.out.println("Original list: " + list);

        try {
            while (iterator.hasNext()) {
                var crtElement = iterator.next();
                System.out.println("Current crtElement: " + crtElement);

                if (crtElement.equals(30)) {
                    list.remove(crtElement);
                }
            }
        } catch (RuntimeException e) {
            System.out.println(e.getClass().getName());
        }

        System.out.println("Modified list: " + list);
        System.out.println();
    }

    private static void addElementFailSafe(List<Integer> data) {
        var list = new CopyOnWriteArrayList<>(data);
        var iterator = list.iterator();

        System.out.println("Add element fail safe");
        System.out.println("Original list: " + list);

        while (iterator.hasNext()) {
            var crtElement = iterator.next();
            System.out.println("Current element: " + crtElement);

            if (crtElement.equals(30)) {
                list.add(100);
            }
        }

        System.out.println("Modified list: " + list);
        System.out.println();
    }

    private static void removeElementFailSafe(List<Integer> data) {
        var list = new CopyOnWriteArrayList<>(data);
        var iterator = list.iterator();

        System.out.println("Remove element fail safe");
        System.out.println("Original list: " + list);

        while (iterator.hasNext()) {
            var crtElement = iterator.next();
            System.out.println("Current crtElement: " + crtElement);

            if (crtElement.equals(30)) {
                list.remove(crtElement);
            }
        }

        System.out.println("Modified list: " + list);
        System.out.println();
    }

}
