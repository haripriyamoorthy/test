package com.in28minutes.oops;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {

	public static void main(String[] args) {
		String input ="ab3&#h8j#&";
		String[] words=input.split(" ");
		List<String> result=Arrays.stream(words).map((word)-> new StringBuilder(word).reverse().toString()).collect(Collectors.toList());
		System.out.println(result);
	}

}
