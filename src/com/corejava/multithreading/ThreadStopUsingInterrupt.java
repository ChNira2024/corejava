package com.corejava.multithreading;
class MyTask3 implements Runnable {
    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            System.out.println(Thread.currentThread().getName() + " is running...");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
                break; // Exit loop when interrupted
            }
        }
        System.out.println(Thread.currentThread().getName() + " has stopped.");
    }
}

public class ThreadStopUsingInterrupt {
    public static void main(String[] args) throws InterruptedException {
        Thread thread = new Thread(new MyTask3());
        thread.start();

        Thread.sleep(3000); // Let the thread run for a while
        thread.interrupt(); // Interrupt the thread
        thread.join(); // Wait for the thread to finish
        System.out.println("Main thread exiting...");
    }
}
