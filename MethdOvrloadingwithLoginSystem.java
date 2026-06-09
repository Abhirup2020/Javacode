package jvfirstprogram;

public class MethdOvrloadingwithLoginSystem {
	
	static void login(String email)
	{
		if(email.endsWith("gmail.com")) {
			System.out.println("Valid Email Id (Gmail Account)");
		}
		else {
			System.out.println("Invalid Email Id, Must have a Gmail account");
		}
	}
	static void login(String email, String password)
		{
			if(email.endsWith("gmail.com")){
				if( password.length()>6) {
				System.out.println("Valid Email Id and Password");
			}
			else {
				System.out.println("Invalid Password, Must be atleast 6 characters ");
			}
				
			}	else {
					System.out.println("Invalid Email Id, Must have a Gmail account");
				}
		}
	static void login(String email, String password, String OTP)
	{
		if(email.endsWith("gmail.com")) {
			if(( password.length()>6)) {
				if(OTP.length()>4) {
					System.out.println("Login Successful with Email ID, Password and OTP");
				}
				else {
					System.out.println("Invalid OTP, Must be atleast 4 characters");
				}
			}
			else {
				System.out.println("Invalid Password, Must be atleast 6 characters");
			}
		}
		else {
			System.out.println("Invalid Email Id, Must have a Gmail account");
		}
	}
	
	public static void main(String[] args) {
		login("abc@gmail.com");
		login("qwe@ymail.com");
		login("abc@gmail.com", "abpassword");
		login("abc@gmail.com", "ert");
		login("ert@hotmail.com", "abpassword");
		login("abc@gmail.com", "abpassword", "784573");
		login("abc@gmail.com", "abpassword","568");
		login("abc@gmail.com", "iopl", "5236478");
		login("qsc@ymail.com", "abpassword", "544568");
	}

}
