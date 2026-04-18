package com.corejava.multithreading;
class MyTask implements Runnable {
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " started.");
        try {
            for (int i = 0; i < 10; i++) {
                System.out.println("Processing step " + i);
                Thread.sleep(1000); // Simulate time-consuming task
            }
        } catch (InterruptedException e) {
            System.out.println(Thread.currentThread().getName() + " was interrupted!");
        }
        System.out.println(Thread.currentThread().getName() + " exiting.");
    }
}

public class InterruptExample {
    public static void main(String[] args) {
        Thread t1 = new Thread(new MyTask(), "WorkerThread");

        t1.start();

        try {
            Thread.sleep(3000); // Let the thread run for 3 seconds
            System.out.println("Interrupting the thread...");
            t1.interrupt(); // Send an interrupt signal to the thread
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
/*
WorkerThread started.
Processing step 0
Processing step 1
Processing step 2
Interrupting the thread...
WorkerThread was interrupted!
WorkerThread exiting.

Explanation::-
Main Thread Interrupts:

After 3 seconds, the main() thread interrupts t1 using t1.interrupt().
Prints: "Interrupting the thread...".
Handling Interruption:

During the next Thread.sleep(1000) in WorkerThread, an InterruptedException is thrown.
The catch block handles the exception and prints:
WorkerThread was interrupted!

*/
