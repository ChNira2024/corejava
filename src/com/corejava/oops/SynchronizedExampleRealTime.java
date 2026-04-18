/*
Synchronized is the modifier applicable for methods and blocks but not for 
variables and classes.
2. If a method or block declared with synchronized keyword then at a time only one 
thread is allow to execute that method or block on the given object.
3. The main advantage of synchronized keyword is we can resolve data 
inconsistency problems.
4. But the main disadvantage is it increases waiting time of the threads and effects 
performance of the system. Hence if there is no specific requirement never 
recommended to use synchronized keyword.
For syncronized methods compulsory implementation should be available , but for 
abstract methods implementation won't be available , Hence abstract - syncronized 
combination is illegal for methods.

Advantages of synchronized::-
==============================
Prevents race conditions.
Ensures data consistency in multithreaded environments.
Simplifies managing shared resources.
Disadvantages of synchronized
Can lead to performance overhead due to blocking.
May cause deadlocks if not implemented carefully.
*/
package com.corejava.oops;


class TicketBooking 
{
    private int availableSeats = 10; // Shared resource

    // Synchronized method to book a ticket
    public synchronized void bookSeat(String customerName, int seatsToBook) 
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

public class SynchronizedExampleRealTime 
{
    public static void main(String[] args) 
	{
        TicketBooking ticketBooking = new TicketBooking();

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
