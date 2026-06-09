package jvfirstprogram;

public class ChekValidUser {
	
	public static void main(String[] args) {
		
		String validusername="Batch67";
		String validpassword="Paswd2026";
		
		String enteredusername="Batch67";
		String enteredpassword="Paswd2026";
				if (validusername.equals(enteredusername))
				{
					if (validpassword.equals(enteredpassword))
					{
						System.out.println("Login Successful");
					}
					else {
						System.out.println("Incorrect Password");
					}
				}
				
					else {
						System.out.println("Invalid username");
						
					}
				
				}
	}
	


