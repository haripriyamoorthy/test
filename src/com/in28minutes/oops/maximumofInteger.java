package com.in28minutes.oops;
import java.util.Arrays;
import java.util.List;


public class maximumofInteger {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> numbers = Arrays.asList();
        int max = numbers.stream()
                        .mapToInt(Integer::intValue)
                        .max()
                        .orElseThrow(null);
        System.out.println("Max element: " + max);
	}

}
