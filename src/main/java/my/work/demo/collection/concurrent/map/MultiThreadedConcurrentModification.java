package my.work.demo.collection.concurrent.map;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MultiThreadedConcurrentModification {

    private static class AddingElementThread extends Thread {
        private final Map<String, Integer> map;

        public AddingElementThread(Map<String, Integer> map) {
            this.map = map;
        }

        @Override
        public void run() {
            try {
                Thread.sleep(1000);
                map.put("z", 100);

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private static class RemovingElementThread extends Thread {
        private final Map<String, Integer> map;

        public RemovingElementThread(Map<String, Integer> map) {
            this.map = map;
        }

        @Override
        public void run() {
            try {
                Thread.sleep(1000);
                map.remove("c");

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    static void main() throws InterruptedException {
        addElementFailFast();
        removeElementFailFast();

        addElementFailSafe();
        removeElementFailSafe();
    }

    private static void addElementFailFast() throws InterruptedException {
        var map = new HashMap<String, Integer>();
        populateMap(map);

        System.out.println("Add element fail fast");
        System.out.println("Original map: " + map);

        var thread = new AddingElementThread(map);
        thread.start();

        var iterator = map.entrySet().iterator();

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

    private static void removeElementFailFast() throws InterruptedException {
        var map = new HashMap<String, Integer>();
        populateMap(map);

        System.out.println("Remove element fail fast");
        System.out.println("Original map: " + map);

        var thread = new RemovingElementThread(map);
        thread.start();

        var iterator = map.entrySet().iterator();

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

    private static void addElementFailSafe() throws InterruptedException {
        var map = new ConcurrentHashMap<String, Integer>();
        populateMap(map);

        System.out.println("Add element fail safe");
        System.out.println("Original map: " + map);

        var thread = new AddingElementThread(map);
        thread.start();

        var iterator = map.entrySet().iterator();

        while (iterator.hasNext()) {
            Thread.sleep(500);
            System.out.println("Current element: " + iterator.next());
        }

        System.out.println("Modified map: " + map);
        System.out.println();
    }

    private static void removeElementFailSafe() throws InterruptedException {
        var map = new ConcurrentHashMap<String, Integer>();
        populateMap(map);

        System.out.println("Remove element fail safe");
        System.out.println("Original map: " + map);

        var thread = new RemovingElementThread(map);
        thread.start();

        var iterator = map.entrySet().iterator();

        while (iterator.hasNext()) {
            Thread.sleep(500);
            System.out.println("Current crtElement: " + iterator.next());
        }

        System.out.println("Modified map: " + map);
        System.out.println();
    }

    private static void populateMap(Map<String, Integer> map) {
        var data = List.of(
                Map.entry("a", 1),
                Map.entry("b", 2),
                Map.entry("c", 3),
                Map.entry("d", 4),
                Map.entry("e", 5));

        data.forEach(entry -> map.put(entry.getKey(), entry.getValue()));
    }

}
