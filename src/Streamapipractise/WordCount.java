package Streamapipractise;


		import java.util.*;
		import java.util.function.Function;
		import java.util.stream.Collectors;

		public class WordCount {
		    public static void main(String[] args) {
		        String str = "javainterview";

		        Map<String, Long> wordCount = Arrays.stream(str.split("\\s+"))  // split by spaces
		                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

		        System.out.println(wordCount);
		    }
		


	}


