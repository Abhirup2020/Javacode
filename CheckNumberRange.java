package jvfirstprogram;

public class CheckNumberRange {
	
	public static void main(String[] args) {
		
		int a=59;
		if ((a>=1 && a<=10)||(a>=11 && a<=20) || (a>=20))
		{
			System.out.println("Number is within the range");
		}
		
		else
		{
			System.out.println("Number is not within the range");
		}
	}

}

