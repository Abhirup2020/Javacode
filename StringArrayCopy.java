package jvfirstprogram;

import java.util.Arrays;
import java.util.Scanner;

public class StringArrayCopy {
	
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input array size
        System.out.print("Enter size of String Array: ");
        int size = sc.nextInt();
        sc.nextLine(); // consume newline

        // Original Array
        String [] arr1 = new String[size];

        // Copy Array
        String [] arr2 = new String[size];

        // Input elements
        System.out.println("Enter String Array Elements:");

        for (int i = 0; i < size; i++) {
            arr1[i] = sc.nextLine();
        }

        // Copy elements from arr1 to arr2
        for (int i = 0; i < size; i++) {
            arr2[i] = arr1[i];
        }

        // Print Arrays
        System.out.println("\nOriginal Array: " + Arrays.toString(arr1));

        System.out.println("Copied Array: " + Arrays.toString(arr2));

        sc.close();
    }

}
