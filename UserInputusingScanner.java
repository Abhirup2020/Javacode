package jvfirstprogram;

import java.util.Scanner;

public class UserInputusingScanner {
	
	public static void main(String[] args) 
		{	
		Scanner s1=new Scanner(System.in);
		System.out.println("Enter the Student Name- ");
		String StudentName=s1.next();
		System.out.println("Enter the Age");
		int age=s1.nextInt();
		System.out.println("Enter the marks for Subject1");
		double mar1=s1.nextDouble();
		System.out.println("Enter the marks for Subject2");
		double mar2=s1.nextDouble();
		System.out.println("Enter the marks for Subject3");
		double mar3=s1.nextDouble();
		System.out.println("Total Marks");
		double sum=mar1+mar2+mar3;
		System.out.println(sum);
		System.out.println("Average");
		double avg = sum/3;
		System.out.println(avg);
		s1.close();
		
	}

}
