package com.corejava.streams;
public class ReverseString_UsingStringBuffer {
    public static void main(String[] args) {
        String input = "Hello";

        String reversed = new StringBuilder(input).reverse().toString();

        System.out.println("Reversed: " + reversed);
    }
}
