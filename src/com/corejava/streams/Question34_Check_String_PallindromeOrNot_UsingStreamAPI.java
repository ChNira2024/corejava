package com.corejava.streams;

import java.util.stream.Stream;

public class Question34_Check_String_PallindromeOrNot_UsingStreamAPI {

	public static void main(String[] args) {

		String str = "racecar";
		String reversed = Stream.of(str.split("")).reduce("", (rev, ch) -> ch + rev);// reverse using reduce

		boolean isPalindrome = str.equalsIgnoreCase(reversed);

		System.out.println(str + " is palindrome? " + isPalindrome);
	}
}

