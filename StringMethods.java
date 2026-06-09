package jvfirstprogram;

import java.util.Scanner;

public class StringMethods {
	 public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        // Input string
	        System.out.print("Enter a string: ");
	        String str = sc.nextLine();

	        // Another string for comparison/concat
	        System.out.print("Enter another string: ");
	        String str2 = sc.nextLine();

	        // 1. length()
	        System.out.println("\n1. Length: " + str.length());

	        // 2. concat()
	        System.out.println("2. Concat: " + str.concat(str2));

	        // 3. equals()
	        System.out.println("3. Equals: " + str.equals(str2));

	        // 4. contains()
	        System.out.println("4. Contains 'a': " + str.contains("a"));

	        // 5. equalsIgnoreCase()
	        System.out.println("5. Equals Ignore Case: " + str.equalsIgnoreCase(str2));

	        // 6. substring(beginIndex)
	        System.out.println("6. Substring from index 2: " + str.substring(2));

	        // 7. substring(beginIndex, endIndex)
	        System.out.println("7. Substring (2, 5): " + str.substring(2, 5));

	        // 8. trim()
	        System.out.println("8. Trim: '" + str.trim() + "'");

	        // 9. charAt()
	        System.out.println("9. Character at index 1: " + str.charAt(1));

	        // 10. indexOf()
	        System.out.println("10. Index of 'a': " + str.indexOf('a'));

	        sc.close();
	    }
	}

