package com.corejava.streams;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class AgeCalculatorInputFromUserUsingLocalDateParseMethod{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your Date of Birth (dd-MM-yyyy): ");
        
        String dobInput = scanner.nextLine();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate birthDate = LocalDate.parse(dobInput, formatter);
        
        int age = Period.between(birthDate, LocalDate.now()).getYears();
        
        System.out.println("Your age is: " + age + " years");
    }
}
