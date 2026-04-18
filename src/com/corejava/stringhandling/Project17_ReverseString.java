package com.corejava.stringhandling;

import java.util.Scanner;

public class Project17_ReverseString
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);

        while (true)
        {
            System.out.println("Enter String:");
            String s1 = scn.nextLine();

            String res = ReverseString.reverse(s1);

            System.out.println("Original: " + s1);
            System.out.println("Reverse : " + res);
        }
    }
}
class ReverseString
{
    public static String reverse(String s)
    {
        StringBuilder res = new StringBuilder();

        for (int i = s.length() - 1; i >= 0; i--)
        {
            res.append(s.charAt(i));
        }

        return res.toString();
    }
}

/*
Enter String:
hello

Original: hello
Reverse : olleh

*/