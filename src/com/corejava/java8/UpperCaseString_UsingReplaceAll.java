package com.corejava.java8;
import java.util.List;
import java.util.ArrayList;

public class UpperCaseString_UsingReplaceAll
{
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(List.of("Alice", "Bob", "Charlie"));

        // Modifying list in place
        names.replaceAll(String::toUpperCase);

        System.out.println(names); // Output: [ALICE, BOB, CHARLIE]
    }
}
//If modifying the existing list is acceptable,