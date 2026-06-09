package jvfirstprogram;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class CollectionMethodsDemo {
	  public static void main(String[] args) {

	        // Create first collection
	        Collection<Integer> marks = new ArrayList<Integer>();

	        // Add marks
	        marks.add(85);
	        marks.add(90);
	        marks.add(75);
	        marks.add(60);

	        // Print collection
	        System.out.println("Marks Collection: " + marks);

	        // Iterate using Iterator
	        System.out.println("\nUsing Iterator:");

	        Iterator<Integer> itr = marks.iterator();

	        while (itr.hasNext()) {
	            System.out.println(itr.next());
	        }

	        // Create second collection
	        Collection<Integer> numbers = new ArrayList<Integer>();

	        numbers.add(100);
	        numbers.add(200);

	        System.out.println("\nNumbers Collection: " + numbers);

	        // addAll()
	        marks.addAll(numbers);

	        System.out.println("\nAfter addAll(): " + marks);

	        // remove()
	        marks.remove(75);

	        System.out.println("\nAfter remove(75): " + marks);

	        // contains()
	        System.out.println("\nContains 90: " + marks.contains(90));

	        // containsAll()
	        System.out.println("ContainsAll(numbers): " + marks.containsAll(numbers));

	        // size()
	        System.out.println("\nSize of Collection: " + marks.size());

	        // removeAll()
	        marks.removeAll(numbers);

	        System.out.println("\nAfter removeAll(): " + marks);

	        // equals()
	        System.out.println("\nmarks equals numbers: " + marks.equals(numbers));

	        // clear()
	        marks.clear();

	        System.out.println("\nAfter clear(): " + marks);

	        // isEmpty()
	        System.out.println("Is Collection Empty: " + marks.isEmpty());
	    }
}
