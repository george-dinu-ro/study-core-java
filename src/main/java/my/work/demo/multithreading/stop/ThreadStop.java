package my.work.demo.multithreading.stop;

public class ThreadStop implements Runnable {

    private boolean isRunning = true;

    public synchronized void stop() {
        this.isRunning = false;
    }

    public synchronized boolean isRunning() {
        return this.isRunning;
    }

    static void main() throws InterruptedException {
        var runnable = new ThreadStop();
        var thread = new Thread(runnable);
        thread.start();

        Thread.sleep(3000);
        runnable.stop();
    }

    @Override
    public void run() {
        System.out.printf("Thread %s started \n", Thread.currentThread().getName());

        while (this.isRunning()) {
            System.out.println("Do some job...");

            try {
                Thread.sleep(1000);

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        System.out.printf("Thread %s stopped \n", Thread.currentThread().getName());
    }

}
