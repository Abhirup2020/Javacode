package jvfirstprogram;

public class NegativeArraySizeDemo {

	 public static void main(String[] args) {

	        try {

	            int arr[] = new int[-5];

	            System.out.println("Array Created");
	        }

	        catch (NegativeArraySizeException e) {

	            System.out.println("Exception Caught: "  + e);
	        }
	    }
}
