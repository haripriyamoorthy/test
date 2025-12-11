package com.in28minutes.oops;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
//import java.util.function.Predicate;
import java.util.stream.Collectors;
public class Vowelscounts {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 List<String> strings = Arrays.asList("apple", "banana", "kiwi", "orange", "pear");
	        Map<String, Long> frequencyMap = strings.stream()
	                .collect(Collectors.toMap(s -> s, s -> s.chars().filter(c -> "AEIOUaeiou".indexOf(c) != -1).count()));
	        long minVowelCount = frequencyMap.values().stream().mapToLong(Long::longValue).min().orElse(0);
	        List<String> minVowelStrings = frequencyMap.entrySet().stream()
	                .filter(entry -> entry.getValue() == minVowelCount)
	                .map(Map.Entry::getKey)
	                .collect(Collectors.toList());
	        System.out.println("String(s) with minimum number of vowels: " + minVowelStrings);
	}

}
