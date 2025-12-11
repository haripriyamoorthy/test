package com.in28minutes.oops;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Sorted {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 List<String> strings = Arrays.asList("banana", "orange", "apple", "grape");
	        List<String> sortedStrings = strings.stream()
	                                            .sorted()
	                                            .collect(Collectors.toList());
	        System.out.println("Sorted strings: " + sortedStrings);
	}

}
