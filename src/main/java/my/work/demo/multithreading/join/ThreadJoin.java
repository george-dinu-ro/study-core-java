package my.work.demo.multithreading.join;

public class ThreadJoin extends Thread {

    private static int sum;

    static void main() throws InterruptedException {
        var thread = new ThreadJoin();
        thread.start();
        thread.join();
        System.out.println("Sum is: " + sum);
    }

    @Override
    public void run() {
        for (var i = 1; i <= 20; i++) {
            try {
                Thread.sleep(100);
                ThreadJoin.sum += i;

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
