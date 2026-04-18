package com.corejava.multithreading;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class MyCallableTask implements Callable<String> {
    private String taskName;

    public MyCallableTask(String taskName) {
        this.taskName = taskName;
    }

    @Override
    public String call() throws Exception {
        System.out.println(Thread.currentThread().getName() + " is executing task: " + taskName);
        Thread.sleep(2000); // Simulating a task that takes time
        return "Result of " + taskName;
    }
}

public class CallableAndFutureExample {
    public static void main(String[] args) {
        // Create a thread pool with 2 threads
        ExecutorService executorService = Executors.newFixedThreadPool(2);

        // Create Callable tasks
        Callable<String> task1 = new MyCallableTask("Task 1");
        Callable<String> task2 = new MyCallableTask("Task 2");

        try {
            // Submit Callable tasks to the ExecutorService
            Future<String> future1 = executorService.submit(task1);
            Future<String> future2 = executorService.submit(task2);

            // Retrieve and print the results of the tasks
            System.out.println("Result from Task 1: " + future1.get());
            System.out.println("Result from Task 2: " + future2.get());
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Shutdown the ExecutorService
            executorService.shutdown();
        }
    }
}
/*
pool-1-thread-1 is executing task: Task 1
pool-1-thread-2 is executing task: Task 2
Result from Task 1: Result of Task 1
Result from Task 2: Result of Task 2
*/