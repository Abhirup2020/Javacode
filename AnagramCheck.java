package jvfirstprogram;

import java.util.Arrays;
import java.util.Scanner;

public class AnagramCheck {

	 public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        // Input two strings
	        System.out.print("Enter first String: ");
	        String str1 = sc.nextLine();

	        System.out.print("Enter second String: ");
	        String str2 = sc.nextLine();

	        // Convert to lowercase
	        str1 = str1.toLowerCase();
	        str2 = str2.toLowerCase();

	        // Convert strings to character arrays
	        char [] arr1 = str1.toCharArray();
	        char [] arr2 = str2.toCharArray();

	        // Sort arrays
	        Arrays.sort(arr1);
	        Arrays.sort(arr2);

	        // Check equality
	        if (Arrays.equals(arr1, arr2)) {
	            System.out.println("Both Strings are Anagram");
	        } else {
	            System.out.println("Both Strings are not Anagram");
	        }

	        sc.close();
	    }
}
