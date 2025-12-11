
	package com.in28minutes.oops;

//import java.util.Arrays;
//import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;


public class  reversed {
		public static void main(String[] args) {
			 String input = "ab3&#h8j#&";

		        // Reverse the string using Java 8 Stream API
		        String reversed = IntStream.range(0, input.length())
		                .mapToObj(i -> input.charAt(input.length() - i - 1))
		                .map(String::valueOf)
		                .collect(Collectors.joining());
		        System.out.println("Reversed String: " + reversed);

		}
			
	}
