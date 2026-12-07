package my.work.demo.multithreading.interrupt;

public class ThreadInterrupt extends Thread {

    static void main() {
        var thread = new ThreadInterrupt();
        thread.start();
        thread.interrupt();
    }

    @Override
    public  void run() {
        try {
            Thread.sleep(1000);
            System.out.println("Long time job...");

        } catch (InterruptedException e) {
            System.out.println(Thread.currentThread().getName() + " got interrupted");
        }
    }
}
