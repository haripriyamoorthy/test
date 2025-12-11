package com.in28minutes.oops;
import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;

public class Averageofall {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
	        OptionalDouble average = numbers.stream()
	                                        .mapToDouble(Integer::doubleValue)
	                                        .average();
	        System.out.println("Average: " + (average.isPresent() ? average.getAsDouble() : "N/A"));
	}

}
