package jvfirstprogram;

import java.util.Scanner;

public class UserInputforLoop {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the value of n-");
		int n=sc.nextInt();
		
		
		// Number 1 to n
		System.out.println("number from 1 to n");
		for(int i=1;i<=n;i++)
		{
			System.out.println(i+ " ");
			
		}
		
		// Even number between 0 to n
		System.out.println("even number between 0 to n");
		for(int i=0; i<=n; i++)
		{
			if (i%2==0)
			{
				System.out.println(i+ " ");
			}
		}
		
		// Odd numbers between 1 to n
		System.out.println("odd numbers between 1 to n");
		for (int i=0; i<=n; i++)
		{
			if(i%2!=0) 
			{
			System.out.println(i+ " ");	
			}
		}
		
		// Sum of first n numbers
		int sum=0;
		System.out.println("Sum of first n numbers");
		for (int i=1; i<=n;i++)
		{
			sum +=i;
		}
			System.out.println(sum+ " ");
			
		//Multiplication table of n
		int mul=0;
		System.out.println("Multiplication table of n");
		for(int i=1; i<=10; i++)
		{
			mul=n*i;
			System.out.println(mul+ " ");
		}
		sc.close();
	}

}
