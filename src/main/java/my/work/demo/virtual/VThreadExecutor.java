package my.work.demo.virtual;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.IntStream;

public class VThreadExecutor {

    static void main() {
        System.out.println("Start tasks");

        ExecutorService executorService = Executors.newVirtualThreadPerTaskExecutor();

        try (executorService) {
            IntStream
                    .range(0, 100)
                    .forEach(i -> {
                        try {
                            Thread.sleep(10);
                            System.out.printf("Task %d is executed by thread %s %n", i, Thread.currentThread());

                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    });

            System.out.println("All tasks are done");
        }
    }

}
