package jvfirstprogram;

import java.util.Scanner;

public class reverse_the_string 
{
public static void main(String[] args)
{
	Scanner d2 = new Scanner(System.in);
	System.out.println("Which String you would like to reverse");
	String input= d2.next();
	String reverse="";
	for(int i=input.length()-1;i>=0;i--)
	{
		char c1=input.charAt(i);
		reverse=reverse+c1;
	}
System.out.println("This is the input: "+input);
System.out.println("This is the output: "+reverse);
}	

}
