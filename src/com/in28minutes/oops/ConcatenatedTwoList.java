package com.in28minutes.oops;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
public class ConcatenatedTwoList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> list1 = Arrays.asList("apple", "banana", "kiwi", "orange", "pear");
        List<String> list2 = Arrays.asList("banana", "orange", "grape", "watermelon");
        List<String> intersection = list1.stream()
                                        .filter(list2::contains)
                                        .collect(Collectors.toList());
        System.out.println("Intersection of lists: " + intersection);
	}

}
