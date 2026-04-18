package com.corejava.streams;
import java.time.LocalDate;
import java.time.Period;

public class AgeCalculatorFromDOB_UsingLocalDateClassOfMethod 
{
    public static void main(String[] args) 
   {
        LocalDate birthDate = LocalDate.of(1995, 5, 10); // Example Date of Birth (YYYY, MM, DD)
        LocalDate currentDate = LocalDate.now(); // Get today's date

        int age = Period.between(birthDate, currentDate).getYears(); // Calculate age

        System.out.println("Age: " + age + " years");
    }
}
/*
C:\Users\Niranjana\Desktop\CoreJava\Streams>java AgeCalculatorFromDOB_UsingPeriodClass
Age: 29 years
*/