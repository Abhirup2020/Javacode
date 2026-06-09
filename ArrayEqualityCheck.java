package jvfirstprogram;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayEqualityCheck {

	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input size of arrays
        System.out.print("Enter size of arrays: ");
        int size = sc.nextInt();

        int [] arr1 = new int[size];
        int [] arr2 = new int[size];

        // Input first array
        System.out.println("Enter elements of first array:");

        for (int i = 0; i < size; i++) {
            arr1[i] = sc.nextInt();
        }

        // Input second array
        System.out.println("Enter elements of second array:");

        for (int i = 0; i < size; i++) {
            arr2[i] = sc.nextInt();
        }

        // Check equality
        boolean result = Arrays.equals(arr1, arr2);

        // Print arrays
        System.out.println("\nFirst Array: " + Arrays.toString(arr1));
        System.out.println("Second Array: " + Arrays.toString(arr2));

        // Output result
        if (result) {
            System.out.println("Both arrays are equal");
        } else {
            System.out.println("Both arrays are not equal");
        }

        sc.close();
    }
}
