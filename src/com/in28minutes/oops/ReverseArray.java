package com.in28minutes.oops;

import java.util.Arrays;

public class ReverseArray {
    public static void main(String[] args) {
        int[] input = {1,2,3,4,5};
        int n=input.length;
        for(int i=0;i<n/2;i++) {
        	int temp=input[i];
        	input[i]=input[n-i-1];
        	input[n-i-1]=temp;
        	
        }
        System.out.println("Reversed string is " + Arrays.toString(input));
        
}
}