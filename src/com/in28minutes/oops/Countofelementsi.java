//package com.in28minutes.oops;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.*;
//import java.util.stream.*;
//
//public class Countofelementsi {
//	List<Integer> listOfIntegers = new ArrayList<>();
//	listOfIntegers.addAll(List.of(1, 2, 4, 2, 1, 5, 5, 5));
//
//	listOfIntegers.stream()
//	              .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
//	              .entrySet()
//	              .stream()
//	              .forEach(e -> System.out.println(e.getKey() + ": " + e.getValue()));
//}
