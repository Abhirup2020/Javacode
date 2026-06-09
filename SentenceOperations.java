package jvfirstprogram;

import java.util.Scanner;

public class SentenceOperations {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input sentence
        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        // 1. Split sentence into words
        String words[] = sentence.split(" ");

        System.out.println("\n1. Words in sentence:");

        for (int i = 0; i < words.length; i++) {
            System.out.println(words[i]);
        }

        // 2. Count number of words
        System.out.println("\n2. Number of words: " + words.length);

        // 3. Reverse the words in sentence
        System.out.println("\n3. Reverse Sentence:");

        for (int i = words.length - 1; i >= 0; i--) {
            System.out.print(words[i] + " ");
        }

        // 4. Count vowels
        int vowels = 0;

        sentence = sentence.toLowerCase();

        for (int i = 0; i < sentence.length(); i++) {

            char ch = sentence.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i'
                    || ch == 'o' || ch == 'u') {

                vowels++;
            }
        }

        System.out.println("\n\n4. Number of vowels: " + vowels);

        sc.close();
    }

}
