package com.in28minutes.oops;

import java.util.HashMap;
import java.util.Map;

public class CountofDup {
    public static void main(String[] args) {
        String input = "java";
        Map<Character, Integer> charCount = new HashMap<>();

        // Count each character        
        for (char c : input.toCharArray()) {
            charCount.put(c, charCount.getOrDefault(c, 0) + 1);
        }

        // Print duplicate characters
        System.out.println("Duplicate characters:");
        for (Map.Entry<Character, Integer> entry : charCount.entrySet()) {
            if (entry.getValue() > 1) {         
                System.out.println(entry.getKey());
            }
        }
    }
}
