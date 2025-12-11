package com.in28minutes.oops;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class stream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Integer[] input= {1,2,3,4,5};
        List<Integer>reversed=Arrays.stream(input).collect(Collectors.toCollection(ArrayList::new));
        Collections.reverse(reversed);
        System.out.println("Reversed list" +reversed);
        
	}

}
