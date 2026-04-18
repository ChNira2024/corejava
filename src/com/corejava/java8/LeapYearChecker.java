/*
if year is divisible by 4 its leap year or
if one year is divisible by both 100 and 400 then its leap year.
*/
package com.corejava.java8;

import java.util.Scanner;

public class LeapYearChecker 
{
    public static void main(String[] args) 
	{
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a year: ");
        int year = scanner.nextInt();

        if (isLeapYear(year)) 
		{
            System.out.println(year + " is a leap year.");
        } else {
            System.out.println(year + " is not a leap year.");
        }
    }

    public static boolean isLeapYear(int year) 
	{
        if (year % 4 == 0) 
		{
            if (year % 100 == 0) 
			{
                return year % 400 == 0;
            } 
			else 
			{
                return true;
            }
        } 
		else 
		{
            return false;
        }
    }
}

/*
isLeapYear(int year) Method Breakdown:
This method is responsible for determining whether the year provided is a leap year based on the leap year rules.

public static boolean isLeapYear(int year)

The method is public (accessible from other parts of the program) and static (can be called without an instance of the class).
It takes an int parameter year and returns a boolean value: true if the year is a leap year and false otherwise.
if (year % 4 == 0)

The first condition checks if the year is divisible by 4. If this is true, the program moves to the next condition.
This rule tells us that a year must be divisible by 4 to be considered a leap year, but there's more to the rule.
if (year % 100 == 0)

This checks if the year is also divisible by 100. If true, the year may not be a leap year (it needs further checking with 400).
return year % 400 == 0;

If the year is divisible by 100, it must also be divisible by 400 to be a leap year.
If the year is divisible by 400, this line will return true, indicating that the year is indeed a leap year.
Otherwise, it will return false, meaning it's not a leap year (e.g., 1900 is not a leap year).
return true;
If the year is divisible by 4 but not divisible by 100, the method will return true, indicating it is a leap year (e.g., 2024 is a leap year).
return false;
If the year is not divisible by 4, the method returns false, indicating the year is not a leap year.
*/