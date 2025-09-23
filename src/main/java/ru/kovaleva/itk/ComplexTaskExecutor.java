package ru.kovaleva.itk;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class ComplexTaskExecutor {

    private final int numberOfTasks;

    public ComplexTaskExecutor(int numberOfTasks) {
        this.numberOfTasks = numberOfTasks;
    }

    public void executeTasks(int tasksCount) {
        ExecutorService executor = Executors.newFixedThreadPool(tasksCount);
        List<Future<Integer>> results = new ArrayList<>();

        CyclicBarrier barrier = new CyclicBarrier(tasksCount,
                () -> System.out.println("barrier")
        );

        for (int i = 1; i <= tasksCount; i++) {
            final int taskId = i;
            results.add(executor.submit(() -> {
                ComplexTask task = new ComplexTask(taskId);
                int result = task.execute();

                try {
                    barrier.await();
                } catch (InterruptedException | BrokenBarrierException e) {
                    Thread.currentThread().interrupt();
                }

                return result;
            }));
        }

        executor.shutdown();
        try {
            if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }

        int sum = results.stream()
                .mapToInt(f -> {
                    try {
                        return f.get();
                    } catch (InterruptedException | ExecutionException e) {
                        Thread.currentThread().interrupt();
                        return 0;
                    }
                })
                .sum();

        System.out.println("Result: " + sum);
    }
}
