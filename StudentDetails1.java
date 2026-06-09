package jvfirstprogram;

import java.util.Scanner;

public class StudentDetails1 {
	
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1st Student
        System.out.println("Enter details of 1st Student:");
        System.out.print("Enter Name: ");
        String name1 = sc.nextLine();

        System.out.print("Enter Initial: ");
        String initial1 = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        int roll1 = sc.nextInt();
        sc.nextLine();

        System.out.println();

        // 2nd Student
        System.out.println("Enter details of 2nd Student:");
        System.out.print("Enter Name: ");
        String name2 = sc.nextLine();

        System.out.print("Enter Initial: ");
        String initial2 = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        int roll2 = sc.nextInt();
        sc.nextLine();

        System.out.println();

        // 3rd Student
        System.out.println("Enter details of 3rd Student:");
        System.out.print("Enter Name: ");
        String name3 = sc.nextLine();

        System.out.print("Enter Initial: ");
        String initial3 = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        int roll3 = sc.nextInt();

        // Output
        System.out.println("\n1 Student:");
        System.out.println("My Name is:->" + name1);
        System.out.println("My Initial is->" + initial1);
        System.out.println("My rollNo is ->" + roll1);

        System.out.println();

        System.out.println("2 Student:");
        System.out.println("My Name is:->" + name2);
        System.out.println("My Initial is->" + initial2);
        System.out.println("My rollNo is ->" + roll2);

        System.out.println();

        System.out.println("3 Student:");
        System.out.println("My Name is:->" + name3);
        System.out.println("My Initial is->" + initial3);
        System.out.println("My rollNo is ->" + roll3);

        sc.close();
    }

}
