package jvfirstprogram;

import java.util.Scanner;

public class StringisPallindrome {
	public static void main(String[] args) 
	{
	Scanner d2 = new Scanner(System.in);
	System.out.println("Enter a String");
	String input= d2.next();
	String reverse="";
	for(int i=input.length()-1;i>=0;i--)
	{
		char c1=	input.charAt(i);
		reverse=	reverse+c1;	
	}
	System.out.println("This is your input=> "+input);
	System.out.println("This is your output=> "+reverse);
	boolean b1=input.equals(reverse);
	if( b1== true)
	{
		System.out.println("It is a Pallindrome");
	}
	else {
		System.out.println("It is not a Pallindrome");
	}
	}

}

