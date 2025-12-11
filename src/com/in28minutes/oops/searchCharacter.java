package com.in28minutes.oops;
import java.util.Arrays;
import java.util.List;

public class searchCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> strings = Arrays.asList("apple", "banana", "orange", "grape");
        char searchChar = 'a';
        long count = strings.stream()
                            .filter(str -> str.contains(String.valueOf(searchChar)))
                            .count();
        System.out.println("Number of strings containing '" + searchChar + "': " + count);
	}

}
