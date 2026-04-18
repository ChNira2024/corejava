/*
Thread:
==========
=>A thread is a lightweight process and is the smallest unit of execution in a program.
=>Java provides two ways to create a thread:
=>Extending the Thread class: By subclassing Thread and overriding its run() method.
=>Implementing the Runnable interface: By creating a class that implements Runnable and passing it to a Thread object.

Thread Lifecycle:
=================
=>The thread goes through different states: New, Runnable, Blocked, Waiting, Timed Waiting, and Terminated.
=>The thread starts in the New state and can transition to the Runnable state. Once it has finished executing, it moves to the Terminated state.


*/
package com.corejava.java8;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class RequestHandler implements Runnable 
{
    private String request;
    public RequestHandler(String request) 
	{
        this.request = request;
    }
    public void run() 
	{
        // Process request
        System.out.println("Processing request: " + request);
    }
}

public class MultithreadingRealTime_WebServer {
    public static void main(String[] args) 
	{
        ExecutorService executorService = Executors.newFixedThreadPool(10); // Thread pool of size 10

        // Simulate incoming requests
        for (int i = 0; i < 20; i++) {
            executorService.execute(new RequestHandler("Request " + (i + 1)));
        }

        executorService.shutdown(); // Shutdown the executor after tasks are completed
    }
}
