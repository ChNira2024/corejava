package com.corejava.multithreading;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class Job implements Runnable {
    private final String jobName;

    public Job(String jobName) {
        this.jobName = jobName;
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " is executing job: " + jobName);
        try {
            Thread.sleep(2000); // Simulating some work
        } catch (InterruptedException e) {
            System.out.println(Thread.currentThread().getName() + " was interrupted.");
        }
        System.out.println(Thread.currentThread().getName() + " has completed job: " + jobName);
    }
}

public class ThreadPoolExample {
    public static void main(String[] args) {
        // Create a Thread Pool with 3 threads
        ExecutorService service = Executors.newFixedThreadPool(3);

        // Submit jobs to the thread pool
        for (int i = 1; i <= 10; i++) {
            service.submit(new Job("Job " + i));
        }

        // Shutdown the ExecutorService
        service.shutdown();
        System.out.println("All jobs have been submitted to the thread pool.");
    }
}
/*
Explanations::-
1.Thread Pool Creation:
ExecutorService service = Executors.newFixedThreadPool(3);Creates a thread pool with 3 threads.
2.Job Submission:
service.submit(new Job("Job " + i)); Submits Runnable tasks (Job) to the thread pool using submit().
3.Graceful Shutdown:service.shutdown();
Initiates an orderly shutdown, ensuring all submitted tasks are completed before terminating.
4.Simulated Work:Thread.sleep(2000);


output::-
All jobs have been submitted to the thread pool.
pool-1-thread-1 is executing job: Job 1
pool-1-thread-2 is executing job: Job 2
pool-1-thread-3 is executing job: Job 3
pool-1-thread-1 has completed job: Job 1
pool-1-thread-1 is executing job: Job 4
pool-1-thread-2 has completed job: Job 2
pool-1-thread-2 is executing job: Job 5
pool-1-thread-3 has completed job: Job 3
pool-1-thread-3 is executing job: Job 6
...

*/