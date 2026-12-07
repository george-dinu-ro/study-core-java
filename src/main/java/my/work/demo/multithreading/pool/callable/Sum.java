package my.work.demo.multithreading.pool.callable;

import java.util.concurrent.Callable;
import java.util.stream.IntStream;

public class Sum implements Callable<Integer> {

    private final int number;

    public Sum(int number) {
        this.number = number;
    }

    public int getNumber() {
        return number;
    }

    @Override
    public Integer call() throws Exception {
        return IntStream
                .rangeClosed(1, this.number)
                .sum();
    }

}
