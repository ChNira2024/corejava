package com.corejava.streams;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Question35_Reverse_Each_Word_InSentence_UsingStreamAPI {

	public static void main(String[] args) {

		String str = "hello world from stream api";
		String reversed = Stream.of(str.split("\\s+")) // split on whitespace
								.map(w -> new StringBuilder(w)
								.reverse()
								. toString()) // reverse each word
								.collect(Collectors. joining(" "));// join with singlespace
		System.out.println(reversed);
	}
}

