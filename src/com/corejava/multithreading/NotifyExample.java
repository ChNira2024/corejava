package com.corejava.multithreading;
class SharedResource3 {
    public synchronized void produce() throws InterruptedException {
        System.out.println("Producing...");
        wait(); // Waits until notified
        System.out.println("Resuming after notify...");
    }

    public synchronized void consume() {
        System.out.println("Consuming...");
        notify(); // Wakes up one waiting thread
    }
}

public class NotifyExample {
    public static void main(String[] args) {
        SharedResource3 resource = new SharedResource3();

        Thread producer = new Thread(() -> {
            try {
                resource.produce();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        Thread consumer = new Thread(resource::consume);

        producer.start();
        consumer.start();
    }
}
/*
output::-
==========
Producing...
Consuming...
Resuming after notify...
*/