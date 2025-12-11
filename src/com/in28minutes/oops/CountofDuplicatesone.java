package com.in28minutes.oops;


import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountofDuplicatesone {
    public static void main(String[] args) {
        String input = "hello world hello stream api hello";

        // Split the string into words and process with Stream API
        Map<String, Long> wordCounts = 
            java.util.Arrays.stream(input.split(" "))
                            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        // Filter and display only duplicates
        wordCounts.entrySet()
                  .stream()
                  .filter(entry -> entry.getValue() > 1) // Filter words that appear more than once
                  .forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue()));
    }
}
