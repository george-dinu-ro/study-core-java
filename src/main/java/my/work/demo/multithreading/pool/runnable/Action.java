package my.work.demo.multithreading.pool.runnable;

public class Action implements Runnable {

    private final String name;

    public Action(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        System.out.printf("Action %s started in thead %s \n", this.name, Thread.currentThread().getName());

        try {
            Thread.sleep(1000);

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.printf("Action %s finished in thead %s \n", this.name, Thread.currentThread().getName());
    }

}
