/*
yield():
1. The yield() method in Java is a static method of the Thread class that allow "to pause current executing Thread for giving the chance of remaining waiting Threads of same priority".
2. If all waiting Threads have the low priority or if there is no waiting Threads then the same Thread will be continued its execution.
3. If several waiting Threads with same priority available then we can't expect exact which Thread will get chance for execution.
4. The Thread which is yielded when it get chance once again for execution is depends on mercy of the Thread scheduler.
5. public static native void yield();
syntax: public static void Thread.yield();
*/
package com.corejava.multithreading;

class MyTask5 extends Thread 
{
    public MyTask5(String name) 
	{
        super(name);
    }
    @Override
    public void run() 
	{
        for (int i = 1; i <= 5; i++) 
		{
            System.out.println(Thread.currentThread().getName() + " is executing iteration " + i);

            // Yield control to other threads
            Thread.yield();
        }
    }
}
public class YieldExample 
{
    public static void main(String[] args) 
	{
        MyTask5 t1 = new MyTask5("Thread 1");
        MyTask5 t2 = new MyTask5("Thread 2");
        MyTask5 t3 = new MyTask5("Thread 3");

        // Start the threads
        t1.start();
        t2.start();
        t3.start();
    }
}

/*
Thread 1 is executing iteration 1
Thread 2 is executing iteration 1
Thread 3 is executing iteration 1
Thread 1 is executing iteration 2
Thread 2 is executing iteration 2
Thread 3 is executing iteration 2
...
*/