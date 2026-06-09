package jvfirstprogram;

import java.util.Scanner;

public class UserInputfactorialforloop {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the value of n-");
		int n=sc.nextInt();
		
		
		int fac=1;
		for(int i=1;i<=n;i++)
			fac=fac*i;
		{
			System.out.println("Factorial of number n is- " +fac);
			
		}
		sc.close();
		
	}

}
