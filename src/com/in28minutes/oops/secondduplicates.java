package com.in28minutes.oops;

import java.util.*;
import java.util.stream.*;

public class secondduplicates {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 2, 4, 5, 3, 6);

        
        Set<Integer> seen = new HashSet<>();
        List<Integer> duplicates = list.stream()
            .filter(n -> !seen.add(n)) // if already seen, it's a duplicate
            .collect(Collectors.toList());

        if (duplicates.size() >= 2)
            System.out.println("Second duplicate: " + duplicates.get(1));
        else
            System.out.println("Less than two duplicates found");
    }
}
