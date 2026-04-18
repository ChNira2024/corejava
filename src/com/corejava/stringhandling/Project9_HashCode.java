package com.corejava.stringhandling;

import java.util.Scanner;

class Project9_HashCode
{
    public static void main(String[] args)
    {
        Scanner bh = new Scanner(System.in);

        while (true)
        {
            System.out.println("Enter name:");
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
                    System.out.println("HashCode of name: " + name.hashCode());
                }
            }
        }
    }
}
