package jvfirstprogram;

import java.util.Arrays;

public class ArrayDemo1 {

	    public static void main(String[] args) {

	        // Integer array
	        boolean [] status = {true, false, true, false, false};
	        
	        // String array
	        double [] marks = {85.5, 78.9, 95.6};

	        // Printing arrays using Arrays.toString()
	        System.out.println("Boolean Array: " + Arrays.toString(status));
	        System.out.println();
	        System.out.println("Double Array: " + Arrays.toString(marks));
	    }
}
