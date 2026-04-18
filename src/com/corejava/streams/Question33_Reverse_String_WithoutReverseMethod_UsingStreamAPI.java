package com.corejava.streams;

import java.util.stream.Stream;

public class Question33_Reverse_String_WithoutReverseMethod_UsingStreamAPI {

	public static void main(String[] args) {

		String str = "stream";
		String reversed = Stream.of(str.split(""))//Stream<String> of characters
								.reduce("", (rev, ch) -> ch + rev);// prepend each char to reverse
		System.out.println("Reversed String: " + reversed);
	}
}

