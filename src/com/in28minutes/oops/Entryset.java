package com.in28minutes.oops;
import java.util.*;
import java.util.stream.*;
public class Entryset {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> listOfIntegers = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);
		listOfIntegers.stream().sorted(Comparator.reverseOrder()).skip(1).limit(1).forEach(System.out::println);
		
		      
		    }
	}


