package jvfirstprogram;

import java.util.Scanner;

public class CharacterCount {

	  public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        // Input String
	        System.out.print("Enter a String: ");
	        String str = sc.nextLine();

	        int alphabets = 0;
	        int numbers = 0;
	        int spaces = 0;
	        int specialChars = 0;

	        // Iterate each character
	        for (int i = 0; i < str.length(); i++) {

	            char ch = str.charAt(i);

	            if (Character.isLetter(ch)) {
	                alphabets++;
	            }
	            else if (Character.isDigit(ch)) {
	                numbers++;
	            }
	            else if (Character.isWhitespace(ch)) {
	                spaces++;
	            }
	            else {
	                specialChars++;
	            }
	        }

	        // Output
	        System.out.println("\nNumber of Alphabets: " + alphabets);
	        System.out.println("Number of Numeric Values: " + numbers);
	        System.out.println("Number of Spaces: " + spaces);
	        System.out.println("Number of Special Characters: " + specialChars);

	        sc.close();
	    }
}
