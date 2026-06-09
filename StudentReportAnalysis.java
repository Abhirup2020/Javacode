package jvfirstprogram;

public class StudentReportAnalysis {

	public static void main(String[] args) {
		int marks = 78;   //Enter any marks 
		if (marks >= 35) {
			System.out.println("Pass");

			if (marks >= 75) {
				System.out.println("Distinction");
			} else if (marks >= 60) {
				System.out.println("First Class");
			} else {
				System.out.println("Second Class");
			}
		} else {
			System.out.println("Fail");
		}

	}

}
