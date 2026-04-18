package com.corejava.multithreading;
class ObjectLevelLockExample {
    public synchronized void syncInstanceMethod1() {
        System.out.println(Thread.currentThread().getName() + " is executing syncInstanceMethod1");
        try {
            Thread.sleep(3000); // Simulate work
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(Thread.currentThread().getName() + " finished syncInstanceMethod1");
    }

    public synchronized void syncInstanceMethod2() {
        System.out.println(Thread.currentThread().getName() + " is executing syncInstanceMethod2");
        try {
            Thread.sleep(2000); // Simulate work
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(Thread.currentThread().getName() + " finished syncInstanceMethod2");
    }

    public void normalInstanceMethod() {
        System.out.println(Thread.currentThread().getName() + " is executing normalInstanceMethod");
    }
}

public class ObjectLevelLockDemo {
    public static void main(String[] args) {
        ObjectLevelLockExample obj = new ObjectLevelLockExample();

        Thread t1 = new Thread(() -> obj.syncInstanceMethod1(), "Thread 1");
        Thread t2 = new Thread(() -> obj.syncInstanceMethod2(), "Thread 2");
        Thread t3 = new Thread(() -> obj.normalInstanceMethod(), "Thread 3");

        t1.start();
        t2.start();
        t3.start();
    }
}
//Thread 1 is executing syncInstanceMethod1
//Thread 3 is executing normalInstanceMethod
//Thread 3 finished normalInstanceMethod
//Thread 1 finished syncInstanceMethod1
//Thread 2 is executing syncInstanceMethod2
//Thread 2 finished syncInstanceMethod2

