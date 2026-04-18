			
package com.corejava.stringhandling;

import java.util.Scanner;

public class Project17_CountString_charAt
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);

        while (true)
        {
            System.out.println("Enter string:");
            String s1 = scn.nextLine();

            while (s1.length() > 0)
            {
                char ch = s1.charAt(0); // pick first character
                int count = 0;

                for (int i = 0; i < s1.length(); i++)
                {
                    if (s1.charAt(i) == ch)
                    {
                        count++;
                    }
                }

                // remove counted character
                s1 = s1.replace(String.valueOf(ch), "");

                if (ch == ' ')
                {
                    System.out.println("Space is found " + count + " times");
                }
                else
                {
                    System.out.println(ch + " is found " + count + " times");
                }
            }
        }
    }
}


/*
 Enter string:
hello world

h is found 1 times
e is found 1 times
l is found 3 times
o is found 2 times
Space is found 1 times
w is found 1 times
r is found 1 times
d is found 1 times

 */


