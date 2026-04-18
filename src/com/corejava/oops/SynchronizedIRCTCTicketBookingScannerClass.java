package com.corejava.oops;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class TicketBooking5{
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

public class SynchronizedIRCTCTicketBookingScannerClass {
    public static void main(String[] args) {
        TicketBooking5 ticketBooking = new TicketBooking5();

        Scanner scanner = new Scanner(System.in);
        int numberOfUsers = 3; // Simulating 3 users
        ExecutorService executor = Executors.newFixedThreadPool(3);

        for (int i = 1; i <= numberOfUsers; i++) {
            // Collect user input dynamically for seat request
            System.out.print("Enter number of seats for User" + i + ": ");
            int seatsToBook = scanner.nextInt();  // Dynamically get the number of seats from the user
            String customerName = "User" + i;     // Create a unique name for each user

            // Submit task to executor
            executor.execute(() -> ticketBooking.bookSeat(customerName, seatsToBook));
        }

        // Shutdown the executor after all tasks are submitted
        executor.shutdown();
        scanner.close(); // Close the scanner to prevent resource leak
    }
}
