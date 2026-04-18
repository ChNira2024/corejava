package com.corejava.multithreading;
class MyRunnable implements Runnable {
    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            System.out.println("Thread is running...");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted during sleep.");
                Thread.currentThread().interrupt(); // Reset interrupted flag after catching
            }
        }
        System.out.println("Thread exiting after interruption.");
    }
}

public class InterruptFlagExample {
    public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(new MyRunnable());
        t.start();
        Thread.sleep(3000);
        t.interrupt();
    }
}
