package lab15;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Program {

    public static void main(String[] args) {

        Counter counter = new Counter();

        ExecutorService executor = Executors.newFixedThreadPool(5);

        for (int i = 0; i < 5; i++) {
            executor.submit(new Worker(counter));
        }

        executor.shutdown();

        while (!executor.isTerminated()) {
            // Wait for tasks to finish
        }

        System.out.println("Final counter value: " + counter.getValue());
    }
}