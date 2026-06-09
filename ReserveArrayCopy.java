package jvfirstprogram;

import java.util.Arrays;
import java.util.Scanner;

public class ReserveArrayCopy {

	 public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        // Input array size
	        System.out.print("Enter size of array: ");
	        int size = sc.nextInt();

	        // Original array
	        int [] arr1 = new int[size];

	        // Reverse copied array
	        int [] arr2 = new int[size];

	        // Input elements
	        System.out.println("Enter array elements:");

	        for (int i = 0; i < size; i++) {
	            arr1[i] = sc.nextInt();
	        }

	        // Copy in reverse order
	        for (int i = 0; i < size; i++) {
	            arr2[i] = arr1[size - 1 - i];
	        }

	        // Print arrays
	        System.out.println("\nOriginal Array: " + Arrays.toString(arr1));

	        System.out.println("Reversed Copied Array: " + Arrays.toString(arr2));

	        sc.close();
	    }
}
