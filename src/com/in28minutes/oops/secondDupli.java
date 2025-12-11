package com.in28minutes.oops;

import java.util.*;

public class secondDupli {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 2, 1);
        Set<Integer> seen = new HashSet<>();
        List<Integer> duplicates = new ArrayList<>();

        for (int num : list) {
            if (seen.contains(num)) {
                if (!duplicates.contains(num)) {
                    duplicates.add(num);
                }
            } else {
                seen.add(num);
            }
        }

        if (duplicates.size() >= 2) {
            System.out.println("Second duplicate: " + duplicates.get(1));
        } else {
            System.out.println("Less than two duplicates found.");
        }
    }
}
