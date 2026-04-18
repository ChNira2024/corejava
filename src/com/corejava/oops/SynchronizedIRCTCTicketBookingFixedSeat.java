package com.corejava.oops;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class TicketBooking2 {
    private int availableSeats = 20; // Total seats available
    private static final int MAX_TICKETS_PER_BOOKING = 6; // Max tickets that can be booked at once

    // Synchronized method to ensure thread safety
    public synchronized void bookSeat(String customerName, int seatsToBook) {
        System.out.println(customerName + " is trying to book " + seatsToBook + " seat(s).");

        // Check if the requested number of seats is more than the allowed limit
        if (seatsToBook > MAX_TICKETS_PER_BOOKING) {
            System.out.println("Booking failed for " + customerName + ". Cannot book more than " 
                                + MAX_TICKETS_PER_BOOKING + " seats at a time.");
        } else if (seatsToBook <= availableSeats) {
            // Proceed with the booking if seats are available
            System.out.println("Booking successful for " + customerName);
            availableSeats -= seatsToBook;
            System.out.println("Seats left: " + availableSeats);
        } else {
            // If there aren't enough seats available
            System.out.println("Booking failed for " + customerName + ". Not enough seats available.");
        }
    }
}

public class SynchronizedIRCTCTicketBookingFixedSeat {
    public static void main(String[] args) {
        TicketBooking2 ticketBooking = new TicketBooking2();
        int numberOfUsers = 10; // Number of users attempting to book
        int seatsRequested = 5; // Fixed number of seats each user requests (can be modified for each user)

        // Thread pool with 5 threads
        ExecutorService executor = Executors.newFixedThreadPool(5);

        for (int i = 1; i <= numberOfUsers; i++) {
            String customerName = "User" + i; // Create a unique name for each user
            int seatsToBook = seatsRequested; // Fixed seat request for each user

            // Submit task to executor
            executor.execute(new Runnable() {
                @Override
                public void run() {
                    ticketBooking.bookSeat(customerName, seatsToBook);
                }
            });
        }

        // Shutdown the executor after all tasks are submitted
        executor.shutdown();
    }
}
