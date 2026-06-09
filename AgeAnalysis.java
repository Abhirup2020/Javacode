package jvfirstprogram;

public class AgeAnalysis {
	public static void main(String[] args) {
        int age = 79; // change this value to test

        if (age >= 18) {

            if (age >= 60) {
                System.out.println("Senior Citizen");
            } else if (age >= 40) {
                System.out.println("Middle-aged Adult");
            } else {
                System.out.println("Adult");
            }

        } else {

            if (age >= 13) {
                System.out.println("Teenager");
            } else {
                System.out.println("Child");
            }

        }
    }
}