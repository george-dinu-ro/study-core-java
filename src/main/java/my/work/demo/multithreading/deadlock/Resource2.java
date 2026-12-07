package my.work.demo.multithreading.deadlock;

public class Resource2 {

    public synchronized void m1(Resource1 resource1) throws InterruptedException {
        System.out.println("Resource2 m1() - " + Thread.currentThread().getName());
        Thread.sleep(2000);


        System.out.println("Invoke Resource1 m2() - " + Thread.currentThread().getName());
        resource1.m2();
    }

    public synchronized void m2() {
        System.out.println("Resource2 m2() - " + Thread.currentThread().getName());
    }

}
