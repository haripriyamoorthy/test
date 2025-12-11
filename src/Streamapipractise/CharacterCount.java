package Streamapipractise;
	import java.util.*;
	import java.util.function.Function;
	import java.util.stream.Collectors;

	public class CharacterCount {
	    public static void main(String[] args) {
	        String str = "javainterview";

	        Map<Character, Long> charCount = str.chars()                           // IntStream of character codes
	                .mapToObj(c -> (char) c)                                       // Convert to Character
	                .collect(Collectors.groupingBy(Function.identity(),           // Group by character
	                        Collectors.counting()));                              // Count occurrences

	        System.out.println(charCount);
	    }
	}


