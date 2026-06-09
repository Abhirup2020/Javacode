package jvfirstprogram;

public class ChkPostvndNegtvandEvenorOdd {
	
	public static void main(String[] args) {
		
		int a=-509;
		int num;
		if(a>0)
		{
			num=a;
			System.out.println(a+ " is a Postive Number");
		}
		else if (a<0)
		{
			num=a;
			System.out.println(a+ " is a Negative Number");
			
		}
		else
		{
			num=a;
		System.out.println("Equal to Zero");
		}
		if (num%2==0)
		{
			System.out.println("Even Number");
		}
		else 
		{
			System.out.println("Odd Number");
		}
			
	}

}
