package jvfirstprogram;

import java.util.Arrays;
import java.util.Scanner;

public class SearchElementInArray {

	  public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        // Input size
	        System.out.print("Enter size of array: ");
	        int size = sc.nextInt();

	        int [] arr = new int[size];

	        // Input array elements
	        System.out.println("Enter array elements:");

	        for (int i = 0; i < size; i++) {
	            arr[i] = sc.nextInt();
	        }

	        // Input number to search
	        System.out.print("Enter number to search: ");
	        int num = sc.nextInt();

	        boolean found = false;

	        // Search element
	        for (int i = 0; i < size; i++) {

	            if (arr[i] == num) {
	                found = true;
	                break;
	            }
	        }

	        // Output
	        System.out.println("\nArray: " + Arrays.toString(arr));

	        if (found) {
	            System.out.println(num + " is present in the array");
	        } else {
	            System.out.println(num + " is not present in the array");
	        }

	        sc.close();
	    }
}
