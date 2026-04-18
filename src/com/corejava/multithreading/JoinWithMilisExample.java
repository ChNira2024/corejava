package com.corejava.multithreading;
class MyThread extends Thread 
{
    public MyThread(String name) 
	{
        super(name);
    }

    @Override
    public void run() 
	{
        System.out.println(getName() + " is executing...");
        try 
		{
            Thread.sleep(3000); // Simulate work
        } 
		catch (InterruptedException e) 
		{
            e.printStackTrace();
        }
        System.out.println(getName() + " has completed.");
    }
}

public class JoinWithMilisExample {
    public static void main(String[] args) {
        // Get reference to the main thread
        Thread mainThread = Thread.currentThread();
        System.out.println("Main Thread Details: " + mainThread);

        MyThread t1 = new MyThread("Thread 1");
        MyThread t2 = new MyThread("Thread 2");

        t1.start();
        t2.start();

        try {
            System.out.println("Main thread (" + mainThread.getName() + ") waiting for Thread 1 to complete for 2 seconds...");
            t1.join(2000); // Main thread waits for 2 seconds for t1 to complete
            System.out.println("Main thread (" + mainThread.getName() + ") waiting for Thread 2 to complete...");
            t2.join(); //The main thread stops and waits for t2 to complete its execution.
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Main thread (" + mainThread.getName() + ") execution resumes.");
    }
}
/*
Main Thread Details: Thread[main,5,main]
Thread 1 is executing...
Thread 2 is executing...
Main thread (main) waiting for Thread 1 to complete for 2 seconds...
Thread 1 has completed.
Main thread (main) waiting for Thread 2 to complete...
Thread 2 has completed.
Main thread (main) execution resumes.

*/