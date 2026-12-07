package my.work.demo.multithreading.yield;

public class ThreadYield extends Thread {

    static void main() throws InterruptedException {
        new ThreadYield().start();

        for (var i = 1; i <= 10; i++) {
            Thread.sleep(100);
            System.out.println("Thread: " + Thread.currentThread().getName());
        }
    }

    @Override
    public void run() {
        Thread.yield();

        for (var i = 1; i <= 10; i++) {
            try {
                Thread.sleep(100);
                System.out.println("Thread: " + Thread.currentThread().getName());

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }
    }
}
