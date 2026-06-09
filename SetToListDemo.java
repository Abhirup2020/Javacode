package jvfirstprogram;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SetToListDemo {

	 public static void main(String[] args) {

	        // Create Set
	        Set<String> set = new HashSet<String>();

	        set.add("Java");
	        set.add("Python");
	        set.add("C++");

	        // Print Set
	        System.out.println("Set Elements: " + set);

	        // Convert Set to List
	        List<String> list = new ArrayList<String>(set);

	        // Add more elements to List
	        list.add("HTML");
	        list.add("CSS");

	        // Print List
	        System.out.println("\nList Elements after adding more elements:");

	        System.out.println(list);
	    }
}
