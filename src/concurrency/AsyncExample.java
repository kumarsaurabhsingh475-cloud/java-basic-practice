package concurrency;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AsyncExample {

    public static void main(String[] args) {

        ExecutorService executor = Executors.newFixedThreadPool(5);

        // Operation 1
        CompletableFuture<Void> op1 =
                CompletableFuture.runAsync(() -> {
                    task("Operation 1");
                }, executor);

        // Operation 2
        CompletableFuture<Void> op2 =
                CompletableFuture.runAsync(() -> {
                    task("Operation 2");
                }, executor);

        // Operation 3
        CompletableFuture<Void> op3 =
                CompletableFuture.runAsync(() -> {
                    task("Operation 3");
                }, executor);

        // Operation 4
        CompletableFuture<Void> op4 =
                CompletableFuture.runAsync(() -> {
                    task("Operation 4");
                }, executor);

        // Operation 5
        CompletableFuture<Void> op5 =
                CompletableFuture.runAsync(() -> {
                    task("Operation 5");
                }, executor);

        // Wait for all 5 operations
        CompletableFuture<Void> allTasks =
                CompletableFuture.allOf(op1, op2, op3, op4, op5);

        // Execute Operation 6 ONLY after all complete
        allTasks.thenRun(() -> {
            System.out.println("Starting Operation 6");
            task("Operation 6");
        }).join();

        executor.shutdown();
    }

    static void task(String name) {
        try {
            System.out.println(name + " started by " +
                    Thread.currentThread().getName());

            Thread.sleep(2000);

            System.out.println(name + " completed");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}