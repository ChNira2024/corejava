package com.corejava.streams;
public class ReverseString_UsingForLoop {
    public static void main(String[] args) {
        String input = "Hello";
        String reversed = "";

        for (int i = input.length() - 1; i >= 0; i--) {
            reversed += input.charAt(i);
        }

        System.out.println("Reversed: " + reversed);
    }
}
