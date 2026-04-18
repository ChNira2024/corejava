package com.corejava.oops;
class TicketBooking10 
{
    private int availableSeats = 10; // Shared resource

    // WithOutSynchronized method to book a ticket
    public  void bookSeat(String customerName, int seatsToBook) 
	{
        System.out.println(customerName + " is trying to book " + seatsToBook + " seat(s).");

        if (seatsToBook <= availableSeats) {
            System.out.println("Booking successful for " + customerName);
            //availableSeats -= seatsToBook;
			availableSeats = availableSeats - seatsToBook;
            System.out.println("Seats left: " + availableSeats); 
        } else {
            System.out.println("Booking failed for " + customerName + ". Not enough seats available.");
        }
    }
}

public class WithoutSynchronizedExampleRealTime 
{
    public static void main(String[] args) 
	{
        TicketBooking10 ticketBooking = new TicketBooking10();

        // Creating multiple threads representing different users
        Thread user1 = new Thread(() -> ticketBooking.bookSeat("Alice", 5));
        Thread user2 = new Thread(() -> ticketBooking.bookSeat("Bob", 4));
        Thread user3 = new Thread(() -> ticketBooking.bookSeat("Charlie", 6));

        // Start threads
        user1.start();
        user2.start();
        user3.start();
    }
}

/*
Alice is trying to book 5 seat(s).
Booking successful for Alice
Seats left: 5
Bob is trying to book 4 seat(s).
Booking successful for Bob
Seats left: 6
Alice is trying to book 5 seat(s).
Booking successful for Alice
Seats left: 0
Charlie is trying to book 6 seat(s).
Booking successful for Charlie
Seats left: -6

*/