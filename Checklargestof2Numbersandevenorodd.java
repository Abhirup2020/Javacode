package jvfirstprogram;

public class Checklargestof2Numbersandevenorodd {

	public static void main(String[] args) {

		int a = 9;
		int b = 52;
		int largest;

		if (a > b) {
			largest = a;
			System.out.println(a + " is largest number");
		} else if (b > a) {
			largest = b;
			System.out.println(b + " is largest number");
		} else {
			largest = a;
			System.out.println("Both are equal");
		}
		if (largest % 2 == 0) {
			System.out.println("Even Number");
		} else {
			System.out.println("Odd Number");

		}

	}

}
