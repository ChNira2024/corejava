package com.corejava.multithreading;
public class ThreadGroupWithAllMethods {
    public static void main(String[] args) {
        // Create a parent thread group
        ThreadGroup parentGroup = new ThreadGroup("Parent Group");

        // Set parent group as daemon
        parentGroup.setDaemon(true);

        // Create a child thread group and childGroup is a subgroup of parentGroup
        ThreadGroup childGroup = new ThreadGroup(parentGroup, "Child Group");

        // Create threads in the parent group
        Thread t1 = new Thread(parentGroup, () -> {
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().getName() + " was interrupted.");
            }
            System.out.println(Thread.currentThread().getName() + " is running.");
        }, "Thread 1");

        Thread t2 = new Thread(parentGroup, () -> {
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().getName() + " was interrupted.");
            }
            System.out.println(Thread.currentThread().getName() + " is running.");
        }, "Thread 2");

        // Start threads
        t1.start();
        t2.start();

        // Display the active thread count
        System.out.println("Active threads in parent group: " + parentGroup.activeCount());

        // Display the active subgroup count
        System.out.println("Active subgroups in parent group: " + parentGroup.activeGroupCount());

        // Print details of the thread group
        System.out.println("\nThread Group Details:");
        parentGroup.list();

        // Check if the thread group is a daemon
        System.out.println("\nIs Parent Group a daemon? " + parentGroup.isDaemon());

        // Interrupt all threads in the group after a delay
        new Thread(() -> {
            try {
                Thread.sleep(2000); // Wait for 2 seconds
                System.out.println("\nInterrupting all threads in Parent Group...");
                parentGroup.interrupt();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();

        // Wait for threads to finish and then destroy the thread group
        new Thread(() -> {
            try {
                Thread.sleep(6000); // Wait for threads to finish
                System.out.println("\nDestroying Parent Group...");
                parentGroup.destroy();
                System.out.println("Parent Group destroyed.");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }
}
/*
Explanation of Methods in the Program
setDaemon(boolean daemon):

Marks the parentGroup as a daemon group, meaning it will not block the JVM from exiting once other non-daemon threads finish.
activeCount():

Displays the number of active threads in the parentGroup.
activeGroupCount():

Displays the number of active subgroups in the parentGroup.
list():

Prints details about the parentGroup and its threads to the console.
isDaemon():

Checks and displays whether the parentGroup is a daemon group.
interrupt():

Interrupts all threads in the parentGroup.
destroy():

Safely destroys the parentGroup once all its threads and subgroups are inactive.

Output::-

Active threads in parent group: 2
Active subgroups in parent group: 1

Thread Group Details:
java.lang.ThreadGroup[name=Parent Group,maxpri=10]
    Thread[Thread 1,5,Parent Group]
    Thread[Thread 2,5,Parent Group]
java.lang.ThreadGroup[name=Child Group,maxpri=10]

Is Parent Group a daemon? true

Interrupting all threads in Parent Group...
Thread 1 was interrupted.
Thread 2 was interrupted.

Destroying Parent Group...
Parent Group destroyed.
*/
/*
Interrupting Threads: The interrupt() method signals threads to stop execution if they are waiting or sleeping.
Destroying Group: The destroy() method can only be called if all threads in the group are terminated.
*/
