package my.work.demo.multithreading.deadlock;

public class Resource1 {

    public synchronized void m1(Resource2 resource2) throws InterruptedException {
        System.out.println("Resource1 m1() - " + Thread.currentThread().getName());
        Thread.sleep(2000);

        System.out.println("Invoke Resource2 m2() - " + Thread.currentThread().getName());
        resource2.m2();
    }

    public synchronized void m2() {
        System.out.println("Resource1 m2() - " + Thread.currentThread().getName());
    }

}
