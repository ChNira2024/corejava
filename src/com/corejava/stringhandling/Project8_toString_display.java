package com.corejava.stringhandling;

import java.util.Scanner;

class Project8_toString_display
{
    public static void main(String[] args)
    {
        Scanner bh = new Scanner(System.in);

        while (true)
        {
            System.out.println("Enter user name:");
            String name = bh.nextLine();

            if (name.isEmpty())
            {
                System.out.println("Name cannot be empty");
            }
            else if (name.isBlank())
            {
                System.out.println("Name cannot be space");
            }
            else
            {
                try
                {
                    Long.parseLong(name);
                    System.out.println("Number cannot be a name");
                }
                catch (NumberFormatException e)
                {
                    System.out.println("Hi " + name);
                    System.out.println("Your name has " + name.length() + " characters");
                }
            }
        }
    }
}
