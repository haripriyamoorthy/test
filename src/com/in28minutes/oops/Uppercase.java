package com.in28minutes.oops;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
public class Uppercase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 List<String> strings = Arrays.asList("apple", "banana", "orange", "grape");
	        List<String> upperCaseStrings = strings.stream()
	                                                .map(String::toUpperCase)
	                                                .collect(Collectors.toList());
	        System.out.println("Uppercase strings: " + upperCaseStrings);
	}

}
