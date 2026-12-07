package my.work.demo.multithreading.pool.runnable;

import java.util.List;
import java.util.concurrent.Executors;

public class ActionPool {

    static void main() {
        var actions = List.of(
                new Action("archive"),
                new Action("clean"),
                new Action("stop"),
                new Action("start"));

        try (var executorService = Executors.newFixedThreadPool(2)) {
            actions.forEach(executorService::execute);
        }
    }

}
