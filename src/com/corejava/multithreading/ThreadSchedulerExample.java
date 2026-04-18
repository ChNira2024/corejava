/*

Q)What is Thread Scheduler and its use?
=>The Thread Scheduler in Java is part of the Java Virtual Machine (JVM) that determines which thread will run when multiple threads are ready to execute. 
=>It manages thread execution based on factors such as thread priority, availability of resources, and the state of the threads.
=>The scheduler only works with threads in the Runnable state. Threads that are in other states (e.g., Blocked, Waiting) are not considered for execution.
=>Higher-priority threads are given preference by the scheduler. Priorities can be set using:

*/
package com.corejava.multithreading;

class MyTask2 extends Thread {
    public MyTask2(String name) {
        super(name);
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + " is executing.");
            try {
                Thread.sleep(500); // Simulate work
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class ThreadSchedulerExample {
    public static void main(String[] args) {
        MyTask2 t1 = new MyTask2("Thread 1");
        MyTask2 t2 = new MyTask2("Thread 2");
        MyTask2 t3 = new MyTask2("Thread 3");

        t1.setPriority(Thread.MIN_PRIORITY); // Priority 1
        t2.setPriority(Thread.NORM_PRIORITY); // Priority 5 (default)
        t3.setPriority(Thread.MAX_PRIORITY); // Priority 10

        t1.start();
        t2.start();
        t3.start();
    }
}
