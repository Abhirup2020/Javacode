package jvfirstprogram;

import java.util.Arrays;
import java.util.Scanner;

public class RuntimeArrayInput {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Integer Array
        System.out.print("Enter size of integer array: ");
        int n = sc.nextInt();

        int []numbers = new int[n];

        System.out.println("Enter integer array elements:");

        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        // String Array
        System.out.print("\nEnter size of string array: ");
        int m = sc.nextInt();
        sc.nextLine(); // consume newline

        String []names = new String[m];

        System.out.println("Enter string array elements:");

        for (int i = 0; i < m; i++) {
            names[i] = sc.nextLine();
        }

        // Printing arrays
        System.out.println("\nInteger Array: " + Arrays.toString(numbers));

        System.out.println("String Array: " + Arrays.toString(names));

        sc.close();
    }
}
