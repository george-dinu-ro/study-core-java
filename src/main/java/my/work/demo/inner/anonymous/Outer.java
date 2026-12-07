package my.work.demo.inner.anonymous;

public class Outer {

    static void main() {
        var runnable = new Runnable() {

            @Override
            public void run() {
                System.out.println("Job done");
            }
        };

        runnable.run();
    }

}
