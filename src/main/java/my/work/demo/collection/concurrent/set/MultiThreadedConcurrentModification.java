package my.work.demo.collection.concurrent.set;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

public class MultiThreadedConcurrentModification {

    private static class AddingElementThread extends Thread {
        private final Set<String> set;

        public AddingElementThread(Set<String> set) {
            this.set = set;
        }

        @Override
        public void run() {
            try {
                Thread.sleep(1000);
                set.add("z");

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private static class RemovingElementThread extends Thread {
        private final Set<String> set;

        public RemovingElementThread(Set<String> set) {
            this.set = set;
        }

        @Override
        public void run() {
            try {
                Thread.sleep(1000);
                set.remove("c");

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    static void main() throws InterruptedException {
        var data = Set.of("a", "b", "c", "d", "e");

        addElementFailFast(data);
        removeElementFailFast(data);

        addElementFailSafe(data);
        removeElementFailSafe(data);
    }

    private static void addElementFailFast(Set<String> data) throws InterruptedException {
        var set = new HashSet<>(data);

        System.out.println("Add element fail fast");
        System.out.println("Original set: " + set);

        var thread = new AddingElementThread(set);
        thread.start();

        var iterator = set.iterator();

        try {
            while (iterator.hasNext()) {
                Thread.sleep(500);
                System.out.println("Current element: " + iterator.next());
            }
        } catch (RuntimeException e) {
            System.out.println(e.getClass().getName());
        }

        System.out.println();
    }

    private static void removeElementFailFast(Set<String> data) throws InterruptedException {
        var set = new HashSet<>(data);

        System.out.println("Remove element fail fast");
        System.out.println("Original set: " + set);

        var thread = new RemovingElementThread(set);
        thread.start();

        var iterator = set.iterator();

        try {
            while (iterator.hasNext()) {
                Thread.sleep(500);
                System.out.println("Current element: " + iterator.next());
            }
        } catch (RuntimeException e) {
            System.out.println(e.getClass().getName());
        }

        System.out.println();
    }

    private static void addElementFailSafe(Set<String> data) throws InterruptedException {
        var set = new CopyOnWriteArraySet<>(data);

        System.out.println("Add element fail safe");
        System.out.println("Original set: " + set);

        var thread = new AddingElementThread(set);
        thread.start();

        var iterator = set.iterator();

        while (iterator.hasNext()) {
            Thread.sleep(500);
            System.out.println("Current element: " + iterator.next());
        }

        System.out.println("Modified set: " + set);
        System.out.println();
    }

    private static void removeElementFailSafe(Set<String> data) throws InterruptedException {
        var set = new CopyOnWriteArraySet<>(data);

        System.out.println("Remove element fail safe");
        System.out.println("Original set: " + set);

        var thread = new RemovingElementThread(set);
        thread.start();

        var iterator = set.iterator();

        while (iterator.hasNext()) {
            Thread.sleep(500);
            System.out.println("Current crtElement: " + iterator.next());
        }

        System.out.println("Modified set: " + set);
        System.out.println();
    }

}
