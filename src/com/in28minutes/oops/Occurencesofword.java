package com.in28minutes.oops;

import java.util.*;

public class Occurencesofword {
    public static void main(String[] args) {
        String str = "Java is great and Java is powerful";
        String[] words = str.split(" ");
        Map<String, Integer> map = new HashMap<>();

        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        System.out.println(map);
    }
}

