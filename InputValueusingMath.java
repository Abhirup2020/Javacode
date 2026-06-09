package jvfirstprogram;

import java.util.Scanner;

public class InputValueusingMath {
	
	public static void main(String[] args) 
		{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the 1st Number: ");
		int a=sc.nextInt();
		System.out.println("Enter the 2nd Number");
		int b=sc.nextInt();
		System.out.println("Square root of 1st number");
		double sqrt=Math.sqrt(a);
		System.out.println(sqrt);
		System.out.println("Maximum of 2 numbers");
		int max=Math.max(a, b);
		System.out.println(max);
		System.out.println("Minimum of 2 numbers");
		int min=Math.min(a, b);
		System.out.println(min);
		System.out.println("Product of 2 numbers");
		int product=Math.multiplyExact(a, b);
		System.out.println(product);
		System.out.println("Sum of 2 numbers");
		int sum=Math.addExact(a, b);
		System.out.println(sum);
		System.out.println("Subtract of 2 numbers");
		int sub=Math.subtractExact(a, b);
		System.out.println(sub);
		System.out.println("Absolute value of 1st number");
		int abs=Math.abs(a);
		System.out.println(abs);
		sc.close();
		
	}

}
