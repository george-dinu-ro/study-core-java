package my.work.demo.collection.concurrent.list;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class MultiThreadedConcurrentModification {

    private static class AddingElementThread extends Thread {
        private final List<Integer> list;

        public AddingElementThread(List<Integer> list) {
            this.list = list;
        }

        @Override
        public void run() {
            try {
                Thread.sleep(1000);
                list.add(100);

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }
    }

    private static class RemovingElementThread extends Thread {
        private final List<Integer> list;

        public RemovingElementThread(List<Integer> list) {
            this.list = list;
        }

        @Override
        public void run() {
            try {
                Thread.sleep(1000);
                list.remove(Integer.valueOf(30));

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }
    }

    static void main() throws InterruptedException {
        var data = List.of(10, 20, 30, 40, 50);

        addElementFailFast(data);
        removeElementFailFast(data);

        addElementFailSafe(data);
        removeElementFailSafe(data);
    }

    private static void addElementFailFast(List<Integer> data) throws InterruptedException {
        var list = new ArrayList<>(data);

        System.out.println("Add element fail fast");
        System.out.println("Original list: " + list);

        var thread = new AddingElementThread(list);
        thread.start();

        var iterator = list.iterator();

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

    private static void removeElementFailFast(List<Integer> data) throws InterruptedException {
        var list = new ArrayList<>(data);

        System.out.println("Remove element fail fast");
        System.out.println("Original list: " + list);

        var thread = new RemovingElementThread(list);
        thread.start();

        var iterator = list.iterator();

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

    private static void addElementFailSafe(List<Integer> data) throws InterruptedException {
        var list = new CopyOnWriteArrayList<>(data);

        System.out.println("Add element fail safe");
        System.out.println("Original list: " + list);

        var thread = new AddingElementThread(list);
        thread.start();

        var iterator = list.iterator();

        while (iterator.hasNext()) {
            Thread.sleep(500);
            System.out.println("Current element: " + iterator.next());
        }

        System.out.println("Modified list: " + list);
        System.out.println();
    }

    private static void removeElementFailSafe(List<Integer> data) throws InterruptedException {
        var list = new CopyOnWriteArrayList<>(data);

        System.out.println("Remove element fail safe");
        System.out.println("Original list: " + list);

        var thread = new RemovingElementThread(list);
        thread.start();

        var iterator = list.iterator();

        while (iterator.hasNext()) {
            Thread.sleep(500);
            System.out.println("Current crtElement: " + iterator.next());
        }

        System.out.println("Modified list: " + list);
        System.out.println();
    }

}
