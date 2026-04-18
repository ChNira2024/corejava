package com.corejava.stringhandling;
import java.util.*;
public class Project15_Find_EmailValidation			// class must be public
{
	public static void main(String[] args) 
	{
		Scanner scn = new Scanner(System.in);
		 while (true)
	        {
	            System.out.println("Enter Email:");
	            String email = scn.nextLine();

	            int atIndex = email.indexOf('@');

	            if (atIndex != -1 && email.indexOf('.', atIndex) != -1)
	            {
	                System.out.println("Activation link sent to your mobile number");
	                System.out.println("Click link to complete registration");
	            }
	            else
	            {
	                System.out.println("Invalid email");
	            }
	        }
	}
}			

/*
Explanation:-
==========
Line 1 ::-
int atIndex = email.indexOf('@');
indexOf('@') searches for the first occurrence of @ in the string email

It returns:
index (position) if found
-1 if not found

a b c @ g m a i l . c o m
0 1 2 3 4 5 6 7 8 9 10 11
atIndex = 3

String email = "abcgmail.com";
atIndex = -1

Line 2 ::-
if (atIndex != -1 && email.indexOf('.', atIndex) != -1)

atIndex != -1(@ symbol exists in the email)
email.indexOf('.', atIndex) != -1(Check if . exists AFTER @)
indexOf('.', atIndex)
starts searching from the position of @, not from the beginning.




*/