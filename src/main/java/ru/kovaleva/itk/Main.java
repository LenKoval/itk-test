package ru.kovaleva.itk;

import java.util.concurrent.*;

public class Main {

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        BlockingQueue<Integer> queue = new BlockingQueue<>(15);

        try (ExecutorService executorService = Executors.newFixedThreadPool(4)) {

            Runnable producer1 = () -> {
                for (int i = 1; i <= 13; i++) {
                    queue.enqueue(i);
                    System.out.println(Thread.currentThread().getName() + " enqueue: " + i + " | size: " + queue.size());
                }
            };
            Runnable producer2 = () -> {
                for (int i = 14; i <= 25; i++) {
                    queue.enqueue(i);
                    System.out.println(Thread.currentThread().getName() + " enqueue: " + i + " | size: " + queue.size());
                }
            };

            Callable<Integer> consumer1 = () -> {
                int sum = 0;
                for (int i = 0; i < 13; i++) {
                    Integer value = queue.dequeue();
                    System.out.println(Thread.currentThread().getName() + " dequeue: " + value + " | size: " + queue.size());
                    sum += value;
                }
                return sum;
            };
            Callable<Integer> consumer2 = () -> {
                int sum = 0;
                for (int i = 0; i < 12; i++) {
                    Integer value = queue.dequeue();
                    System.out.println(Thread.currentThread().getName() + " dequeue: " + value + " | size: " + queue.size());
                    sum += value;
                }
                return sum;
            };

            executorService.submit(producer1);
            executorService.submit(producer2);

            Future<Integer> result1 = executorService.submit(consumer1);
            Future<Integer> result2 = executorService.submit(consumer2);

            executorService.shutdown();
            if (!executorService.awaitTermination(30, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
            }

            System.out.println("Сумма consumer1: " + result1.get());
            System.out.println("Сумма consumer2: " + result2.get());
        }
    }
}
