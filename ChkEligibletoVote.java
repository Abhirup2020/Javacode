package jvfirstprogram;

public class ChkEligibletoVote {
	
	public static void main(String[] args) {
		
		int age=70;
		if(age >= 18)
		{
			System.out.println("Eligible to Vote");
			if(age >= 60)
			{
				System.out.println("Senior Citizen");
			}
		}
		else
		{
			System.out.println("Not Eligible to Vote");
		}
	}

}
