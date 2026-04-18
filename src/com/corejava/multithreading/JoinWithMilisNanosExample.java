package com.corejava.multithreading;
class WorkerThread extends Thread {
    public WorkerThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        System.out.println(getName() + " is starting...");
        try {
            Thread.sleep(5000); // Simulate task duration of 5 seconds
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(getName() + " has finished.");
    }
}

public class JoinWithMilisNanosExample {
    public static void main(String[] args) {
        WorkerThread worker = new WorkerThread("WorkerThread");
        worker.start();

        try {
            System.out.println("Main thread waiting for WorkerThread to complete (2 seconds max)...");
            worker.join(2000, 500000); // Wait for 2 seconds and 500,000 nanoseconds
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Main thread resumes. Is WorkerThread alive? " + worker.isAlive());
    }
}
/*
WorkerThread is starting...
Main thread waiting for WorkerThread to complete (2 seconds max)...
Main thread resumes. Is WorkerThread alive? true
WorkerThread has finished.

*/
