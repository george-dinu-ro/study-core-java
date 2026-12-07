package my.work.demo.multithreading.deadlock;

public class DeadlockThread implements Runnable {

    private Resource1 resource1 = new Resource1();

    private Resource2 resource2 = new Resource2();

    public DeadlockThread() throws InterruptedException {
        new Thread(this).start();
        resource2.m1(resource1);
    }

    static void main() throws InterruptedException {
        new DeadlockThread();
    }

    @Override
    public void run() {
        try {
            this.resource1.m1(this.resource2);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
