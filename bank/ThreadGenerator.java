package com.image.bank;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ThreadGenerator{
    public static void main(String[] args) throws Exception {
        // Create a fixed thread pool (adjust size based on your CPU)
        ExecutorService executor = Executors.newFixedThreadPool(10000); // e.g., 100 threads

        // Create a list of 10,000 Callable tasks
        List<Callable<String>> tasks = new ArrayList<>(10000);

        for (int i = 1; i <= 10000000; i++) {
            int taskId = i; // need final/effectively final for lambda
            tasks.add(() -> {
                // Simulate some work
                Thread.sleep(1);
                return "Task " + taskId + " completed by " + Thread.currentThread().getName();
            });
        }

        // Execute all tasks in parallel and wait for all to complete
        List<Future<String>> results = executor.invokeAll(tasks);

        // Process results (optional)
        for (Future<String> future : results) {
            System.out.println(future.get());
        }

        executor.shutdown();
    }
}
