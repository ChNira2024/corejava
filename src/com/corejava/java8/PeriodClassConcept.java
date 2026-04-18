/*
=>The Period class in Java (introduced in Java 8 as part of the java.time package) represents a quantity of time in terms of years, months, and days. 
=>It represents a period of time in terms of years, months, and days. 
=>The Period class is useful for date arithmetic and can be used to calculate the difference between two dates or to add/subtract a period to/from a date.
=>Period objects are immutable, meaning once created, their values cannot be changed.

Methods of Period ::-
=====================
of(int years, int months, int days)	Creates a Period of specified years, months, and days.
ofYears(int years)	Creates a Period representing only years.
ofMonths(int months)	Creates a Period representing only months.
ofDays(int days)	Creates a Period representing only days.
between(LocalDate startDate, LocalDate endDate)	Calculates the period between two dates.
getYears() / getMonths() / getDays()	Gets the number of years, months, or days in the period.
plus(Period period)	Adds another Period.
minus(Period period)	Subtracts another Period.
isZero()	Checks if the Period is zero.
isNegative()	Checks if the Period is negative.
negated()	Negates the values in the Period.

*/
package com.corejava.java8;

import java.time.LocalDate;
import java.time.Period;

public class PeriodClassConcept 
{
    public static void main(String[] args) 
	{
        // Create a period of 2 years, 3 months, and 15 days
        Period period = Period.of(2, 3, 15);
        System.out.println("Period: " + period); // Output: P2Y3M15D
		
		//period between dates
		LocalDate startDate = LocalDate.of(2020, 1, 1);
        LocalDate endDate = LocalDate.of(2023, 3, 15);
         period = Period.between(startDate, endDate);
        System.out.println("Years: " + period.getYears());   // Output: 3
        System.out.println("Months: " + period.getMonths()); // Output: 2
        System.out.println("Days: " + period.getDays());     // Output: 14
		
		//adding and subtract method
		LocalDate date = LocalDate.of(2023, 1, 1);

        // Add 1 year, 2 months, and 15 days
        Period periodToAdd = Period.of(1, 2, 15);
        LocalDate newDate = date.plus(periodToAdd);
        System.out.println("New Date: " + newDate); // Output: 2024-03-16

        // Subtract 6 months
        Period periodToSubtract = Period.ofMonths(6);
        LocalDate earlierDate = newDate.minus(periodToSubtract);
        System.out.println("Earlier Date: " + earlierDate); // Output: 2023-09-16
    }
}
