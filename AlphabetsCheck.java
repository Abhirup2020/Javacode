package jvfirstprogram;

import java.util.Scanner;

public class AlphabetsCheck {

	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input String
        System.out.print("Enter a String: ");
        String str = sc.nextLine();

        // Check using regex
        if (str.matches("[a-zA-Z]+")) {
            System.out.println("String contains only alphabets");
        } else {
            System.out.println("String does not contain only alphabets");
        }

        sc.close();
    }
}
