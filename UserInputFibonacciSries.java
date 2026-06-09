package jvfirstprogram;

import java.util.Scanner;

public class UserInputFibonacciSries {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the value of n- ");
		int n=sc.nextInt();
		
		 int fibo = 1;
		for(int i=1; i<=n; i++)
		{
			fibo=fibo+i;
			System.out.println(" " +fibo);
		}
	}
	

}
