package com.corejava.multithreading;
class SharedResource {
    private boolean available = false;

    public synchronized void produce() {
        while (available) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("Produced an item.");
        available = true;
        notifyAll();
    }

    public synchronized void consume() {
        while (!available) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("Consumed an item.");
        available = false;
        notifyAll();
    }
}

public class InterThreadCommunicationExample {
    public static void main(String[] args) {
        SharedResource resource = new SharedResource();

        Thread producer = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                resource.produce();
            }
        });

        Thread consumer = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                resource.consume();
            }
        });

        producer.start();
        consumer.start();
    }
}
/*
output::
======
Produced an item.
Consumed an item.
Produced an item.
Consumed an item.
Produced an item.
Consumed an item.
Produced an item.
Consumed an item.
Produced an item.
Consumed an item.

SharedResource Class::-
private boolean available = false;
This boolean flag indicates whether an item has been produced (true) or not (false).
It's used to control the coordination between the producer and consumer.
public synchronized void produce()

This method is synchronized to ensure that only one thread can access it at a time (either producer or consumer).
while (available)

If available is true, it means the item is already produced, and the producer thread needs to wait until the consumer consumes it.
This ensures that the producer doesn't overwrite the item before the consumer processes it.
wait()

The wait() method pauses the current thread (producer in this case) and releases the lock on the shared resource.
It allows other threads (consumer) to access the synchronized block.
System.out.println("Produced an item.");

Indicates that an item has been successfully produced.
available = true;

Marks that an item has been produced and is ready for consumption.
notifyAll();

Wakes up all threads that are waiting on the monitor of this object.
In this case, it signals the consumer thread to resume its operation.
public synchronized void consume()

Similar to produce(), this method is synchronized to ensure that only one thread accesses it at a time.
while (!available)

If available is false, it means there is no item to consume, so the consumer thread waits until the producer produces an item.
System.out.println("Consumed an item.");

Indicates that an item has been successfully consumed.
available = false;

Marks that the item has been consumed, allowing the producer to produce the next item.
notifyAll();

Wakes up all threads waiting on the monitor of this object, signaling the producer thread to produce the next item.
Main Class (InterThreadCommunicationExample)
SharedResource resource = new SharedResource();

Creates a shared instance of the SharedResource class that both producer and consumer threads will use.
Thread producer = new Thread(() -> { ... });

Creates a producer thread using a lambda expression. The producer calls resource.produce() five times to produce five items.
Thread consumer = new Thread(() -> { ... });

Creates a consumer thread using a lambda expression. The consumer calls resource.consume() five times to consume five items.
producer.start();

Starts the producer thread, which invokes the produce() method of the SharedResource class.
consumer.start();

Starts the consumer thread, which invokes the consume() method of the SharedResource class.



*/