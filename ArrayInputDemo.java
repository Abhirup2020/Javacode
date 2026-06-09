package jvfirstprogram;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayInputDemo {

	 public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        // Input size for int array
	        System.out.print("Enter size of integer array: ");
	        int size1 = sc.nextInt();

	        int [] arr1 = new int[size1];

	        // Input integer array elements
	        System.out.println("Enter integer array elements:");

	        for (int i = 0; i < size1; i++) {
	            arr1[i] = sc.nextInt();
	        }

	        // Input size for String array
	        System.out.print("\nEnter size of String array: ");
	        int size2 = sc.nextInt();
	        sc.nextLine(); // consume newline

	        String [] arr2 = new String[size2];

	        // Input string array elements
	        System.out.println("Enter String array elements:");

	        for (int i = 0; i < size2; i++) {
	            arr2[i] = sc.nextLine();
	        }

	        // Print arrays
	        System.out.println("\nInteger Array: " + Arrays.toString(arr1));

	        System.out.println("String Array: " + Arrays.toString(arr2));

	        sc.close();
	    }
}
