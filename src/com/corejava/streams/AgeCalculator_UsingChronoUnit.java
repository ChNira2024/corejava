package com.corejava.streams;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class AgeCalculator_UsingChronoUnit {
    public static void main(String[] args) {
        LocalDate birthDate = LocalDate.of(1995, 5, 10);
        LocalDate currentDate = LocalDate.now();

        long age = ChronoUnit.YEARS.between(birthDate, currentDate);

        System.out.println("Age: " + age + " years");
    }
}
