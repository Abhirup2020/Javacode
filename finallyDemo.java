package jvfirstprogram;

public class finallyDemo {
	  public static void main(String[] args) {

	        try {

	            int result = 10 / 0;

	            System.out.println(result);
	        }

	        catch (ArithmeticException e) {

	            System.out.println("Exception Handled");
	        }

	        finally {

	            System.out.println("Finally Block Executed");
	        }

	        System.out.println("Program Continues...");
	    }
	}
