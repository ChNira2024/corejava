package com.corejava.oops;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class TicketBooking3 {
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

public class SynchronizedIRCTCTicketBookingManualSeatARray {
    public static void main(String[] args) {
        TicketBooking3 ticketBooking = new TicketBooking3();

        // Array representing seat requests for each user
        int[] seatRequests = {5, 6, 7, 3, 4, 6, 2, 5, 4, 6}; // Seat requests for each user

        // Thread pool with 5 threads (maximum of 5 concurrent users)
        ExecutorService executor = Executors.newFixedThreadPool(5);

        for (int i = 0; i < seatRequests.length; i++) {
            String customerName = "User" + (i + 1); // Create a unique name for each user
            int seatsToBook = seatRequests[i]; // Get the seat request for this user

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
