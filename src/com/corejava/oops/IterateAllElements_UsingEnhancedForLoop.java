package com.corejava.oops;
import java.util.ArrayList;
import java.util.List;

public class IterateAllElements_UsingEnhancedForLoop 
{
    public static void main(String[] args) 
	{
        List<String> names = new ArrayList<>();
        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");

        // Enhanced for-loop (uses Iterable internally)
        for (String name : names) {
            System.out.println(name);
        }
    }
}

/*
Alice
Bob
Charlie


*/