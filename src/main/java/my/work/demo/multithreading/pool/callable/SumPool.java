package my.work.demo.multithreading.pool.callable;

import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SumPool {

    static void main() {
        var numbers = List.of(
                new Sum(10),
                new Sum(20),
                new Sum(30),
                new Sum(40),
                new Sum(50));

        try (var executorService = Executors.newFixedThreadPool(2)) {
            numbers.forEach(number -> {
                try {
                    SumPool.displaySum(executorService, number);

                } catch (ExecutionException | InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });
        }
    }

    private static void displaySum(ExecutorService executorService, Sum number) throws ExecutionException, InterruptedException {
        System.out.printf("Sum of (1..%d): %d \n", number.getNumber(), executorService.submit(number).get());
    }

}
