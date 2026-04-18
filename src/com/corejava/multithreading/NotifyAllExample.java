package com.corejava.multithreading;
class SharedResource2 {
    public synchronized void produce() throws InterruptedException {
        System.out.println(Thread.currentThread().getName() + " Producing...");
        wait(); // Waits until notified
        System.out.println(Thread.currentThread().getName() + " Resuming after notifyAll...");
    }

    public synchronized void consume() {
        System.out.println("Consuming...");
        notifyAll(); // Wakes up all waiting threads
    }
}

public class NotifyAllExample {
    public static void main(String[] args) {
        SharedResource2 resource = new SharedResource2();

        Thread producer1 = new Thread(() -> {
            try {
                resource.produce();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "Producer1");

        Thread producer2 = new Thread(() -> {
            try {
                resource.produce();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "Producer2");

        Thread consumer = new Thread(resource::consume);

        producer1.start();
        producer2.start();
        consumer.start();
    }
}
/*
output::-
========
Producer1 Producing...
Producer2 Producing...
Consuming...
Producer1 Resuming after notifyAll...
Producer2 Resuming after notifyAll...

When to Use
notify(): When you know exactly which thread needs to proceed, or when only one thread is sufficient to handle the task.
notifyAll(): When multiple threads may need to proceed, and you can't guarantee which specific thread should handle the next task.
*/