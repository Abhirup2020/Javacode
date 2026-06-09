package jvfirstprogram;

public class SwitchCaseMarks {
	
	public static void main(String[] args) {
        int marks = 68; // you can change this value
        int category;

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks");
            
        }
            if (marks < 35) {
                category = 0; // Fail
            } else if (marks >= 75) {
                category = 1; // Distinction
            } else if (marks >= 60) {
                category = 2; // First Class
            } else {
                category = 3; // Second Class
            }
	
        
        switch (category) {
        case 0:
            System.out.println("Fail");
            break;
        case 1:
            System.out.println("Distinction pass");
            break;
        case 2:
            System.out.println("First Class pass");
            break;
        case 3:
            System.out.println("Second Class pass");
            break;
        default:
            System.out.println("Invalid");
    }
	}
}
