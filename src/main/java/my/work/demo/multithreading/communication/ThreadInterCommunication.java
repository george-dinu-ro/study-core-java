package my.work.demo.multithreading.communication;

public class ThreadInterCommunication extends Thread {

    private static final Object LOCK = new Object();

    private static boolean isJobDone;

    private static int sum;

    static void main() throws InterruptedException {
        var thread = new ThreadInterCommunication();
        thread.start();

        synchronized (ThreadInterCommunication.LOCK) {
            while (!ThreadInterCommunication.isJobDone) {
                System.out.println("Waiting ...");

                ThreadInterCommunication.LOCK.wait();
                System.out.println("Sum is: " + ThreadInterCommunication.sum);
            }
        }
    }

    @Override
    public void run() {
        for (var i = 1; i <= 20; i++) {
            ThreadInterCommunication.sum += i;
            try {
                Thread.sleep(100);

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        synchronized (ThreadInterCommunication.LOCK) {
            ThreadInterCommunication.isJobDone = true;
            ThreadInterCommunication.LOCK.notify();
        }
    }

}
