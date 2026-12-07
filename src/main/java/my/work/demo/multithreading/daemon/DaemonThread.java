package my.work.demo.multithreading.daemon;

public class DaemonThread extends Thread {

    static void main() {
        nonDaemonThread();
        daemonThread();
    }

    private static void nonDaemonThread() {
        var thread = new DaemonThread();
        thread.start();
    }

    private static void daemonThread() {
        var thread = new DaemonThread();
        thread.setDaemon(true);
        thread.start();
    }

    @Override
    public void run() {
        for (var i = 1; i <= 10; i++) {
            System.out.println(i);

            try {
                Thread.sleep(200);

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
