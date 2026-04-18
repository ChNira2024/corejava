/*
Q)How to kill a Thread in the middle of the line?
We can call stop() method to stop a Thread in the middle then it will be entered into dead state immediately.
=>public final void stop(); 
=>stop() method has been deprecated and hence not recommended to use.
suspend and resume methods::-
-----------------------------
=> A Thread can suspend another Thread by using suspend() method then that Thread will be paused temporarily.
=>A Thread can resume a suspended Thread by using resume() method then suspended Thread will continue its execution. 
1. public final void suspend();
2. public final void resume();
=> Both methods are deprecated and not recommended to use..
=======================================================================================
Best Practices to Stop a Thread::-
---------------------------------
Instead of killing a thread, you should use a graceful shutdown mechanism. This involves:

Using a Volatile Flag:
Use a volatile boolean flag that the thread periodically checks. If the flag is set, the thread terminates itself safely.

Interrupting the Thread:
Use Thread.interrupt() to signal the thread to stop, and handle InterruptedException properly.
*/
package com.corejava.multithreading;

class MyTask4 implements Runnable {
    private volatile boolean running = true;

    public void stop() {
        running = false; // Signal the thread to stop
    }

    @Override
    public void run() {
        while (running) {
            System.out.println(Thread.currentThread().getName() + " is running...");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
                break; // Exit loop if interrupted
            }
        }
        System.out.println(Thread.currentThread().getName() + " has stopped.");
    }
}

public class ThreadStopUsingVolatileFlag {
    public static void main(String[] args) throws InterruptedException {
        MyTask4 task = new MyTask4();
        Thread thread = new Thread(task);
        thread.start();

        Thread.sleep(3000); // Let the thread run for a while
        task.stop(); // Signal the thread to stop
        thread.join(); // Wait for the thread to finish
        System.out.println("Main thread exiting...");
    }
}


