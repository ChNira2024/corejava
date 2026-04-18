package com.corejava.oops;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class TicketBooking4 {
    private int availableSeats = 20; // Shared resource (total seats)
    private static final int MAX_TICKETS_PER_BOOKING = 6; // IRCTC rule

    // Synchronized method to ensure thread safety
    public synchronized void bookSeat(String customerName, int seatsToBook) {
        System.out.println(customerName + " is trying to book " + seatsToBook + " seat(s).");

        if (seatsToBook > MAX_TICKETS_PER_BOOKING) {
            System.out.println("Booking failed for " + customerName + ". Cannot book more than " 
                                + MAX_TICKETS_PER_BOOKING + " seats at a time.");
        } else if (seatsToBook <= availableSeats) {
            System.out.println("Booking successful for " + customerName);
            availableSeats -= seatsToBook;
            System.out.println("Seats left: " + availableSeats);
        } else {
            System.out.println("Booking failed for " + customerName + ". Not enough seats available.");
        }
    }
}

public class SynchronizedIRCTCTicketBookingRandomSeat {
    public static void main(String[] args) {
        TicketBooking4 ticketBooking = new TicketBooking4();

        // Number of users
        int numberOfUsers = 10;
        Random random = new Random();

        // Thread pool to manage threads efficiently
        ExecutorService executor = Executors.newFixedThreadPool(5);

        for (int i = 1; i <= numberOfUsers; i++) {
            String customerName = "User" + i;
            int seatsToBook = random.nextInt(8) + 1; // Random seats between 1 and 8

            executor.execute(() -> ticketBooking.bookSeat(customerName, seatsToBook));
        }

        executor.shutdown(); // Shutdown the executor after all tasks are submitted
    }
}
/*
Runnable task = new Runnable() {
    @Override
    public void run() {
        ticketBooking.bookSeat(customerName, seatsToBook);
    }
};

executor.execute(task);
*/