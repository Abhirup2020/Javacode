package jvfirstprogram;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetDemo {

	 public static void main(String[] args) {

	        // Create HashSet
	        Set<String> set1 = new HashSet<String>();

	        // 1. Add elements
	        set1.add("Java");
	        set1.add("Python");
	        set1.add("C++");

	        // 2. Add duplicate elements
	        set1.add("Java");

	        // 3. Print all elements
	        System.out.println("Set Elements: " + set1);

	        // 4. Check size
	        System.out.println("\nSize of Set: " + set1.size());

	        // 5. Check contains()
	        System.out.println("\nContains Python: " + set1.contains("Python"));

	        // 6. Iterate using iterator()
	        System.out.println("\nUsing Iterator:");

	        Iterator<String> itr = set1.iterator();

	        while (itr.hasNext()) {
	            System.out.println(itr.next());
	        }

	        // 7. Create another set
	        Set<String> set2 = new HashSet<String>();

	        set2.add("HTML");
	        set2.add("CSS");

	        System.out.println("\nSecond Set: " + set2);

	        // addAll()
	        set1.addAll(set2);

	        System.out.println("\nAfter addAll(): " + set1);

	        // containsAll()
	        System.out.println("\nContainsAll(set2): " + set1.containsAll(set2));

	        // equals()
	        System.out.println("\nEquals(set2): " + set1.equals(set2));

	        // remove()
	        set1.remove("C++");

	        System.out.println("\nAfter remove(): " + set1);

	        // removeAll()
	        set1.removeAll(set2);

	        System.out.println("\nAfter removeAll(): " + set1);

	        // clear()
	        set1.clear();

	        System.out.println("\nAfter clear(): " + set1);

	        // isEmpty()
	        System.out.println("\nIs Set Empty: " + set1.isEmpty());
	    }
}
