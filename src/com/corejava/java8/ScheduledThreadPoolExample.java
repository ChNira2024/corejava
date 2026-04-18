package com.corejava.java8;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledThreadPoolExample {
    public static void main(String[] args) {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);

        Runnable task = () -> System.out.println("Executing Task at " + System.currentTimeMillis());

        // Schedule task to execute after 2 seconds delay
        scheduler.schedule(task, 2, TimeUnit.SECONDS);

        // Schedule task to execute repeatedly with a fixed delay of 3 seconds
        scheduler.scheduleAtFixedRate(task, 0, 3, TimeUnit.SECONDS);
    }
}

/*
What Happens in the Code?

Creating the Scheduler:
ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);
A thread pool with 2 threads is created, allowing tasks to run concurrently if needed.

Defining the Task:
Runnable task = () -> System.out.println("Executing Task at " + System.currentTimeMillis());
This task, when executed, prints the current system time.

Scheduling Tasks
One-Time Task:
scheduler.schedule(task, 2, TimeUnit.SECONDS);
Schedules the task to execute once after a delay of 2 seconds.

Periodic Task:
scheduler.scheduleAtFixedRate(task, 0, 3, TimeUnit.SECONDS);
Schedules the task to execute repeatedly:

Initial Delay: 0 seconds (starts immediately).
Period: Executes every 3 seconds.

Expected Behavior
After the program starts:
The first task (one-time) will execute after a 2-second delay.
The periodic task will start immediately and then execute every 3 seconds.

Example Output:
Executing Task at 1699627882000 // One-time task after 2 seconds
Executing Task at 1699627882003 // Periodic task starts immediately
Executing Task at 1699627885003 // Periodic task after 3 seconds
Executing Task at 1699627888003 // Periodic task after 3 seconds
...
Important Notes
Concurrency:

The thread pool size (2 here) determines how many tasks can run simultaneously.
If the thread pool is too small, tasks may be queued.
scheduleAtFixedRate vs scheduleWithFixedDelay:

scheduleAtFixedRate: The period is measured from the start time of one execution to the start time of the next.
scheduleWithFixedDelay: The delay is measured from the end time of one execution to the start time of the next.
Shutdown:

The scheduler should be properly shut down to release resources. Use scheduler.shutdown().

*/