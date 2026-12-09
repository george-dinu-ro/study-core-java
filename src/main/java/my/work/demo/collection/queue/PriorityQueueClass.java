package my.work.demo.collection.queue;

import java.util.List;
import java.util.PriorityQueue;

public class PriorityQueueClass {

    static void main() {
        add();
        offer();

        element();
        peek();

        remove();
        poll();
    }

    private static void add() {
        var queue = new PriorityQueue<Integer>();
        queue.add(3);
        queue.add(5);
        queue.add(1);
        queue.add(2);
        queue.add(4);

        System.out.println("\n Adding elements to queue");

        while (!queue.isEmpty()) {
            System.out.print(queue.poll() + " ");
        }

        System.out.println();
    }

    private static void offer() {
        var queue = new PriorityQueue<Integer>();
        queue.offer(3);
        queue.offer(5);
        queue.offer(1);
        queue.offer(2);
        queue.offer(4);

        System.out.println("\n Offer elements to queue");

        while (!queue.isEmpty()) {
            System.out.print(queue.poll() + " ");
        }

        System.out.println();
    }

    private static void element() {
        var queue = new PriorityQueue<>(List.of(1));
        System.out.println("\n Element for not empty queue");
        System.out.println(queue.element());

        queue = new PriorityQueue<>();
        System.out.println("\n Element for empty queue");

        try {
            System.out.println(queue.element());

        } catch (RuntimeException e) {
            System.out.println(e.getClass().getName() + ":" + e.getMessage());
        }
    }

    private static void peek() {
        var queue = new PriorityQueue<>(List.of(1));
        System.out.println("\n Peek for not empty queue");
        System.out.println(queue.peek());

        queue = new PriorityQueue<>();
        System.out.println("\n Peek for empty queue");
        System.out.println(queue.peek());
    }

    private static void remove() {
        var queue = new PriorityQueue<>(List.of(1));
        System.out.println("\n Remove for not empty queue");
        System.out.println(queue.remove());
        System.out.println("\n Queue");
        System.out.println(queue);

        queue = new PriorityQueue<>();
        System.out.println("\n Remove for empty queue");
        try {
            System.out.println(queue.remove());

        } catch (RuntimeException e) {
            System.out.println(e.getClass().getName() + ":" + e.getMessage());
        }

        System.out.println("\n Queue");
        System.out.println(queue);
    }

    private static void poll() {
        var queue = new PriorityQueue<>(List.of(1));
        System.out.println("\n Poll for not empty queue");
        System.out.println(queue.poll());
        System.out.println("\n Queue");
        System.out.println(queue);

        queue = new PriorityQueue<>();
        System.out.println("\n Poll for empty queue");
        System.out.println(queue.poll());

        System.out.println("\n Queue");
        System.out.println(queue);
    }

}
