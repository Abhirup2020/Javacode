package jvfirstprogram;

import java.util.Scanner;

public class Iterate_each_Character_at_a_String
{
	 public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a string: ");
	        String str = sc.nextLine();

	        System.out.println("Characters in the string:");

	        // Iterating each character using for loop
	        for (int i = 0; i < str.length(); i++) 
	        {
	        	char c1=str.charAt(i);
	        	System.out.println("Character at index " + i + " = " + c1);
	        }
	 }
}
	 
