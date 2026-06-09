package jvfirstprogram;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ArrayExceptionDemo {

	 public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        try {

	            System.out.print("Enter Array Size: ");
	            int size = sc.nextInt();

	            int arr[] = new int[size];

	            System.out.print("Enter Index to Access: ");
	            int index = sc.nextInt();

	            System.out.println("Element = " + arr[index]);
	        }

	        catch (InputMismatchException e) {

	            System.out.println("InputMismatchException Occurred");
	        }

	        catch (ArrayIndexOutOfBoundsException e) {

	            System.out.println("ArrayIndexOutOfBoundsException Occurred");
	        }

	        catch (NegativeArraySizeException e) {

	            System.out.println("NegativeArraySizeException Occurred");
	        }

	        sc.close();
	    }
}
