package jvfirstprogram;

public class SmartCalculator {
	static void addition(int a, int b)
	{
		int c=a+b;
		System.out.println("Addition of two numbers: " +c);
	}
	static void addition(int a, int b, int c)
	{
		int d=a+b+c;
		System.out.println("Addition of three numbers: " +d);
	}
	static void multiplication(double a,double b)
	{
		double c=a*b;
		System.out.println("Multiplication of two numbers: " +c);
	}
	static void subtraction (int a, double b)
	{
		double c =a-b;
		System.out.println("Subtraction of two numbers: " +c);
	}
	public static void main(String[] args) {
		{
			addition(20,25);
			addition(20,45,65);
			multiplication(45.6,58.3);
			subtraction(78,35.2);
		}
	}
}
