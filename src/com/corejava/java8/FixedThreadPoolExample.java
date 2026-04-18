/*
Thread pooling ::-
==================
=>Thread pooling in Java is a technique used to manage a pool of worker threads that can be reused to execute multiple tasks.
=>Java provides built-in support for thread pooling through the Executor framework in the java.util.concurrent package.
=>

Key Classes and Interfaces in Thread Pooling::-
===========================================
Executor: The base interface for launching tasks.
           Example: Executor executor = Executors.newFixedThreadPool(5);
ExecutorService: A more advanced subinterface of Executor that provides lifecycle management for threads (e.g., shutdown).
Executors:  A utility class that provides factory methods to create thread pools.

Common Thread Pool Types ::-
==============================
Fixed Thread Pool:
-----------------
Creates a fixed number of threads.
Tasks are queued if all threads are busy.
Suitable for applications with a consistent number of tasks.
syntax: ExecutorService executor = Executors.newFixedThreadPool(5);

Cached Thread Pool::-
------------------
Creates threads as needed but reuses previously created threads if available.
Suitable for short-lived tasks.
syntax: ExecutorService executor = Executors.newCachedThreadPool();

Scheduled Thread Pool:
-----------------------
Used for executing tasks periodically or after a delay.
Useful for tasks like scheduled backups or reminders.
syntax: ScheduledExecutorService executor = Executors.newScheduledThreadPool(5);

*/
package com.corejava.java8;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class Task implements Runnable {
    private String taskName;

    public Task(String taskName) {
        this.taskName = taskName;
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " is executing task: " + taskName);
        try {
            Thread.sleep(1000); // Simulate task execution time
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

public class FixedThreadPoolExample {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3); // Create a thread pool with 3 threads

        for (int i = 1; i <= 10; i++) {
            executor.execute(new Task("Task " + i)); // Submit tasks to the executor
        }

        executor.shutdown(); // Shut down the executor after task submission
    }
}

/*
pool-1-thread-1 is executing task: Task 1
pool-1-thread-2 is executing task: Task 2
pool-1-thread-3 is executing task: Task 3
pool-1-thread-1 is executing task: Task 4
pool-1-thread-2 is executing task: Task 5
pool-1-thread-3 is executing task: Task 6
...

*/

/*
//using ExecutorService submit() method
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadPoolExample {
    public static void main(String[] args) {
        // Create a thread pool with a fixed number of threads
        ExecutorService executorService = Executors.newFixedThreadPool(5);

        // Submit tasks to the thread pool
        for (int i = 1; i <= 10; i++) {
            int taskNumber = i;
            executorService.submit(() -> {System.out.println("Executing task " + taskNumber + " by " + Thread.currentThread().getName());
											try {
												// Simulate some work with sleep
												Thread.sleep(2000);
											} catch (InterruptedException e) {
												Thread.currentThread().interrupt();
											}
										});
        }

        // Shutdown the executor service
        executorService.shutdown();
    }
}
*/
/*
Explanation:
ExecutorService: Manages a pool of threads.

newFixedThreadPool(5): Creates a thread pool with a fixed number of 5 threads.

submit(): Submits tasks to the thread pool. If more than 5 tasks are submitted, the additional tasks will wait until a thread becomes available.

shutdown(): Initiates an orderly shutdown of the executor service, allowing previously submitted tasks to complete.
*/