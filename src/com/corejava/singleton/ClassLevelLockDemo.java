package com.corejava.singleton;
class ClassLevelLockExample {
    public static synchronized void staticSyncMethod1() {
        System.out.println(Thread.currentThread().getName() + " is executing staticSyncMethod1");
        try {
            Thread.sleep(3000); // Simulate work
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(Thread.currentThread().getName() + " finished staticSyncMethod1");
    }

    public static synchronized void staticSyncMethod2() {
        System.out.println(Thread.currentThread().getName() + " is executing staticSyncMethod2");
        try {
            Thread.sleep(2000); // Simulate work
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(Thread.currentThread().getName() + " finished staticSyncMethod2");
    }

    public static void normalStaticMethod() 
	{
    System.out.println(Thread.currentThread().getName() + " is executing normalStaticMethod");
    try {
        Thread.sleep(1000); // Simulate some work
    } catch (InterruptedException e) {
        e.printStackTrace();
    }
    System.out.println(Thread.currentThread().getName() + " finished normalStaticMethod");
}

}

public class ClassLevelLockDemo {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> ClassLevelLockExample.staticSyncMethod1(), "Thread 1");
        Thread t2 = new Thread(() -> ClassLevelLockExample.staticSyncMethod2(), "Thread 2");
        Thread t3 = new Thread(() -> ClassLevelLockExample.normalStaticMethod(), "Thread 3");

        t1.start();
        t2.start();
        t3.start();
    }
}
/*
Explanation:

Thread 1 acquires the class-level lock and executes staticSyncMethod1. Other threads must wait for it to release the lock to execute any static synchronized method.
Thread 3 executes normalStaticMethod without waiting because it does not require the class-level lock.

output:
Thread 1 is executing staticSyncMethod1
Thread 3 is executing normalStaticMethod
Thread 3 finished normalStaticMethod
Thread 1 finished staticSyncMethod1
Thread 2 is executing staticSyncMethod2
Thread 2 finished staticSyncMethod2
*/