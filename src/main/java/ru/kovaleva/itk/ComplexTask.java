package ru.kovaleva.itk;

public class ComplexTask {

    private final int taskId;

    public ComplexTask(int taskId) {
        this.taskId = taskId;
    }

    public int execute() {
        int size = taskId * 100;
        int[] array = new int[size];

        for (int i = 0; i < size; i++) {
            array[i] = i + 1;
        }
        int sum = 0;
        for (int value : array) {
            sum += value * value;
        }

        System.out.println(Thread.currentThread().getName() + " taskId " + taskId + ":" + sum);
        return sum;
    }
}
