package com.in28minutes.oops;
import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;
public class Median {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
	        OptionalDouble median = numbers.stream().mapToInt(Integer::intValue).sorted()
	                                        .skip((numbers.size() - 1) / 2)
	                                        .limit(numbers.size() % 2 == 0 ? 2 : 1)
	                                        .average();
	        System.out.println("Median of the list: " + (median.isPresent() ? median.getAsDouble() : "N/A"));
	    }
	}


