package com.in28minutes.oops;

import java.util.*;
import java.util.stream.*;

public class OccurenceofElements {
    public static void main(String[] args) {
        Integer[] arr = {1, 1, 2, 2, 3, 4, 5};

        // Using Stream API to count occurrences
        Map<Integer, Long> occurrences = Arrays.stream(arr)
                .collect(Collectors.groupingBy(e -> e, Collectors.counting()));

        // Print the result
        occurrences.forEach((key, value) -> 
            System.out.println(key + " occurs " + value + " times"));
    }
}

