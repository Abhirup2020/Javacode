package jvfirstprogram;

public class CheckDivisibleby3or5orboth {

	public static void main(String[] args) {
		
		int a=10;
		if(a%3==0 && a%5==0)
		{
			System.out.println("Number is divisible by 3 and 5");
		}

		else 
		{
			System.out.println("Number is not divible by 3 and 5");
		}
	}
}
