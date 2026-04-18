/*
Date and Time API: (Joda-Time API) :-
===================================
=>until java 1.7version the classes present in java.util package to handle Date and Time(like Date,Calendar,TimeZoneetc) are not upto the mark with respect to 
convenience and performance.
=>To overcome this problem in the 1.8v oracle people introduced Joda-Time API.This API developed by joda.org and available in java in the form of java.time package.

Commonly Used Classes in Joda-Time ::-
========================================
DateTime: Represents a specific date and time.
LocalDate: Represents a date without time.
LocalTime: Represents a time without a date.
Duration: Represents a duration in milliseconds.
Period: Represents a time period in terms of years, months, and days.
Interval: Represents a time interval between two instants.

<dependency>
    <groupId>joda-time</groupId>
    <artifactId>joda-time</artifactId>
    <version>2.12.5</version>
</dependency>

*/
package com.corejava.java8;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class JodaTimeConcept   // name can stay
{
    public static void main(String[] args)
    {
        // Current date & time
        LocalDateTime now = LocalDateTime.now();
        System.out.println("Current Date and Time: " + now);

        // Formatting
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        System.out.println("Formatted Date and Time: " + now.format(formatter));

        // Date manipulation
        LocalDateTime today = LocalDateTime.now();
        System.out.println("Tomorrow: " + today.plusDays(1));
        System.out.println("Next Month: " + today.plusMonths(1));
        System.out.println("Last Year: " + today.minusYears(1));

        // Difference between dates
        LocalDate startDate = LocalDate.of(2024, 12, 1);
        LocalDate endDate   = LocalDate.of(2024, 12, 31);
        long daysBetween = ChronoUnit.DAYS.between(startDate, endDate);
        System.out.println("Days between: " + daysBetween);

        // Time zones
        LocalDateTime utc =
                LocalDateTime.now(ZoneId.of("UTC"));
        LocalDateTime india =
                LocalDateTime.now(ZoneId.of("Asia/Kolkata"));
        System.out.println("UTC Time: " + utc);
        System.out.println("India Time: " + india);

        // LocalDate
        LocalDate date = LocalDate.now();
        System.out.println("Today Date: " + date);

        int dd = date.getDayOfMonth();
        int mm = date.getMonthValue();
        int yy = date.getYear();
        System.out.printf("%n%d-%d-%d", dd, mm, yy);

        // LocalTime
        LocalTime time = LocalTime.now();
        System.out.printf("%n%d:%d:%d:%d",
                time.getHour(),
                time.getMinute(),
                time.getSecond(),
                time.getNano());
    }
}



/*

output:
Current Date and Time: 2024-12-03T15:30:00.123Z
Formatted Date and Time: 03/12/2024 15:30:00
Days between: 30



*/