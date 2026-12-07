package my.work.demo.virtual;

public class CThread implements Runnable {

    static void main() throws InterruptedException {
        platformThread();
        virtualThread();
    }

    private static void platformThread() {
        Thread.ofPlatform().unstarted(new CThread()).start();
    }

    private static void virtualThread() throws InterruptedException {
        var thread = Thread.ofVirtual().unstarted(new CThread());
        thread.start();
        thread.join();
    }

    @Override
    public void run() {
        System.out.printf("Thread %s started \n", Thread.currentThread().getName());

        try {
            Thread.sleep(2000);

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.printf("Thread %s ended \n", Thread.currentThread().getName());
    }

}
