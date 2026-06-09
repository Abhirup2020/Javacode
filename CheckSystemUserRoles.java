package jvfirstprogram;

public class CheckSystemUserRoles {
	public static void main(String[] args) {
		String validusername = "Batch67";
		String validpassword = "Paswd2026";

		String enteredusername = "Batch67";
		String enteredpassword = "Paswd2026";
		String role = "Admin";
		if (validusername.equals(enteredusername)) {
			if (validpassword.equals(enteredpassword)) {
				if (role.equals("Admin")) {
					System.out.println("Full Access");
				} else if (role.equals("User")) {
					System.out.println("Limited Access");
				} else {
					System.out.println("Guest Access");
				}
			} else {
				System.out.println("Wrong Password");
			}
		} else {
			System.out.println("Invalid Username");
		}
	}

}
