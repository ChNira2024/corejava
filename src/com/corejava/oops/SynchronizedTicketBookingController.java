//package com.corejava.oops;
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.web.bind.annotation.*;
//
//@SpringBootApplication
//public class TicketBookingApplication {
//
//    public static void main(String[] args) {
//        SpringApplication.run(TicketBookingApplication.class, args);
//    }
//}
//
//class TicketBooking {
//    private int availableSeats = 20;
//    private static final int MAX_TICKETS_PER_BOOKING = 6;
//
//    public synchronized String bookSeat(String customerName, int seatsToBook) 
//	{
//        if (seatsToBook > MAX_TICKETS_PER_BOOKING) {
//            return "Booking failed for " + customerName + ". Cannot book more than " + MAX_TICKETS_PER_BOOKING + " seats at a time.";
//        } else if (seatsToBook <= availableSeats) {
//            availableSeats -= seatsToBook;
//            return "Booking successful for " + customerName + ". Seats left: " + availableSeats;
//        } else {
//            return "Booking failed for " + customerName + ". Not enough seats available.";
//        }
//    }
//}
//
//@RestController
//@RequestMapping("/ticket-booking")
//class SynchronizedTicketBookingController 
//{
//
//    private TicketBooking ticketBooking = new TicketBooking();
//
//    @PostMapping("/book")
//    public String bookSeat(@RequestParam String customerName, @RequestParam int seatsToBook) 
//	{
//        return ticketBooking.bookSeat(customerName, seatsToBook);
//    }
//}
