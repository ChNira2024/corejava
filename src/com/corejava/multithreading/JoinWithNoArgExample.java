package com.corejava.multithreading;
class MyThread2 extends Thread {
    public MyThread2(String name) {
        super(name);
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(getName() + " is executing iteration " + i);
            try {
                Thread.sleep(1000); // Simulate some work
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println(getName() + " has completed.");
    }
}

public class JoinWithNoArgExample {
    public static void main(String[] args) {
        MyThread2 t1 = new MyThread2("Thread 1");
        MyThread2 t2 = new MyThread2("Thread 2");

        t1.start();
        t2.start();

        try {
            System.out.println("Main thread waiting for Thread 1 to complete...");
            t1.join(); // Main thread waits for t1 to complete
            System.out.println("Main thread waiting for Thread 2 to complete...");
            t2.join(); // Main thread waits for t2 to complete
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Main thread execution resumes.");
    }
}
/*
output:-
Thread 1 is executing iteration 1
Thread 2 is executing iteration 1
Thread 1 is executing iteration 2
Thread 2 is executing iteration 2
Thread 1 is executing iteration 3
Thread 2 is executing iteration 3
Thread 1 has completed.
Main thread waiting for Thread 2 to complete...
Thread 2 has completed.
Main thread execution resumes.
*/