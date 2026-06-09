package jvfirstprogram;

import java.util.Scanner;

public class StringArrayIteration {
	
	public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        // Input String
	        System.out.print("Enter a String: ");
	        String str = sc.nextLine();

	        // Convert String to character array
	        char arr[] = str.toCharArray();

	        // Iterate using array
	        System.out.println("Characters in the String:");

	        for (int i = 0; i < arr.length; i++) {
	            System.out.println(arr[i]);
	        }

	        sc.close();
	    }
}
