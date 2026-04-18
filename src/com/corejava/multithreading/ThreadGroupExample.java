package com.corejava.multithreading;
public class ThreadGroupExample {
    public static void main(String[] args) {
        // Create a parent thread group
        ThreadGroup parentGroup = new ThreadGroup("Parent Group");

        // Create a child thread group and also childThread is a subgroup of parentThread
        ThreadGroup childGroup = new ThreadGroup(parentGroup, "Child Group");

        // Create threads in the parent group
        Thread t1 = new Thread(parentGroup, () -> {
            System.out.println(Thread.currentThread().getName() + " is running.");
        }, "Thread 1");

        Thread t2 = new Thread(parentGroup, () -> {
            System.out.println(Thread.currentThread().getName() + " is running.");
        }, "Thread 2");

        // Start threads
        t1.start();
        t2.start();

        // Display information about thread groups
        System.out.println("Active threads in parent group: " + parentGroup.activeCount());
        System.out.println("Active subgroups in parent group: " + parentGroup.activeGroupCount());
		

        // List the thread group details
        parentGroup.list();
    }
}

/*
Thread 1 is running.
Thread 2 is running.
Active threads in parent group: 2
Active subgroups in parent group: 1
java.lang.ThreadGroup[name=Parent Group,maxpri=10]
    Thread[Thread 1,5,Parent Group]
    Thread[Thread 2,5,Parent Group]
java.lang.ThreadGroup[name=Child Group,maxpri=10]
*/

/*
 // Create threads in the parent group
        Thread t1 = new Thread(parentGroup, () -> {
            System.out.println(Thread.currentThread().getName() + " is running.");
        }, "Thread 1");

--------same as below---------
Thread t1 = new Thread(parentGroup, "Thread 1") {
    @Override
    public void run() {
        System.out.println(getName() + " is running.");
    }
};

*/