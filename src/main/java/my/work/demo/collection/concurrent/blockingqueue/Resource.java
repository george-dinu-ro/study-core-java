package my.work.demo.collection.concurrent.blockingqueue;

import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class Resource {

    public void put(BlockingQueue<String> queue) {
        getData()
                .forEach(item -> {
                    try {
                        Thread.sleep(1000);
                        System.out.println("Publisher publish: " + item);
                        queue.put(item);

                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                });
    }

    public void take(BlockingQueue<String> queue) {
        while (true) {
            try {
                Thread.sleep(1000);
                System.out.println("Subscriber read: " + queue.take());

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private List<String> getData() {
        return List.of("a", "b", "c", "d", "e");
    }

    static void main() {
        var queue = new ArrayBlockingQueue<String>(1);
        var resource = new Resource();

        var publisher = new Thread(() -> resource.put(queue));
        var subscriber = new Thread(() -> resource.take(queue));

        publisher.start();
        subscriber.start();
    }

}
