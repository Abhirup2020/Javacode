package jvfirstprogram;

public class MethdOvrldngValidateScore {
	
	void validateScore(int score) {
		if(score>=0 && score<=100)
				{
			System.out.println("Valid Score");
				}
		else {
			System.out.println("Invalid Score");
		}
	}
	void validateScore(int score, int passingScore) 
		{
			if(score>=0 && score<=100) {
			if(score>=passingScore) {
				System.out.println("PASS");
			}
			else
			{
				System.out.println("FAIL");
			}
		}
			else {
				System.out.println("Invalid Score");
			}
		}
	void validateScore(int score, int passingScore, boolean isBonus) {
		        if (score >= 0 && score <= 100) {
		            if (score >= passingScore && isBonus) {
		                System.out.println("Student is excellent");
		            } else if (score >= passingScore) {
		                System.out.println("Student passed but not excellent");
		            } else {
		                System.out.println("Student failed");
		            }
		        } else {
		            System.out.println("Invalid score");
		        }
		    }
		 public static void main(String[] args) {
			 
			MethdOvrldngValidateScore vs=new MethdOvrldngValidateScore();
			vs.validateScore(85);
			vs.validateScore(120);
			vs.validateScore(75, 40);
			vs.validateScore(30, 40);
			vs.validateScore(150, 40);
	        vs.validateScore(90, 40, true);
	        vs.validateScore(90, 40, false);
	        vs.validateScore(35, 40, true);
	        vs.validateScore(120, 40, true);
		}
}
