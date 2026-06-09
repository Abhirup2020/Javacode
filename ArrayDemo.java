package jvfirstprogram;

import java.util.Arrays;

public class ArrayDemo {

	    public static void main(String[] args) {

	        // Integer array
	        int [] numbers = {10, 20, 30, 40, 50};
	        
	        // String array
	        String [] names = {"Rahul", "Amit", "Sneha"};

	        // Character array
	        char [] letters = {'A', 'B', 'C', 'D'};

	        // Printing arrays using Arrays.toString()
	        System.out.println("Integer Array: " + Arrays.toString(numbers));
	        System.out.println();
	        System.out.println("String Array: " + Arrays.toString(names));
	        System.out.println();
	        System.out.println("Character Array: " + Arrays.toString(letters));
	        
	    }
}
