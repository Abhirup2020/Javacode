package jvfirstprogram;

public class ContinueDemo {
	 public static void main(String[] args) {

	        // 1. Numbers divisible by 3
	        System.out.println("Numbers divisible by 3:");

	        for (int i = 1; i <= 100; i++) {

	            if (i % 3 != 0) {
	                continue;
	            }

	            System.out.print(i + " ");
	        }

	        // 2. Even numbers
	        System.out.println("\n\nEven Numbers:");

	        for (int i = 1; i <= 100; i++) {

	            if (i % 2 != 0) {
	                continue;
	            }

	            System.out.print(i + " ");
	        }

	        // 3. Odd numbers
	        System.out.println("\n\nOdd Numbers:");

	        for (int i = 1; i <= 100; i++) {

	            if (i % 2 == 0) {
	                continue;
	            }

	            System.out.print(i + " ");
	        }

	        // 4. Numbers not divisible by 4
	        System.out.println("\n\nNumbers not divisible by 4:");

	        for (int i = 1; i <= 100; i++) {

	            if (i % 4 == 0) {
	                continue;
	            }

	            System.out.print(i + " ");
	        }
	    }
}
