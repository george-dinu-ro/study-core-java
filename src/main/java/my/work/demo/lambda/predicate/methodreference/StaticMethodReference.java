package my.work.demo.lambda.predicate.methodreference;

public class StaticMethodReference {

    private static void sayHello() {
        System.out.println("Hello World!");
    }

    static void main() {
        Runnable r = StaticMethodReference::sayHello;
        new Thread(r).start();
    }

}
