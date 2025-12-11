package com.in28minutes.oops;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
public class concantenatedString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 List<String> strings = Arrays.asList("apple", "banana", "orange", "grape");
	        String concatenatedString = strings.stream()
	                                            .collect(Collectors.joining());
	        System.out.println("Concatenated string: " + concatenatedString);
	}

}
