package jvfirstprogram;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ListToSetDemo {

	 public static void main(String[] args) {

	        // Create List
	        List<String> list = new ArrayList<String>();

	        list.add("Java");
	        list.add("Python");
	        list.add("C++");
	        list.add("Java"); // duplicate element

	        // Print List
	        System.out.println("List Elements: " + list);

	        // Convert List to Set
	        Set<String> set = new HashSet<String>(list);

	        // Add more elements to Set
	        set.add("HTML");
	        set.add("CSS");

	        // Print Set
	        System.out.println("\nSet Elements after adding more elements:");

	        System.out.println(set);
	    }
}
