package jvfirstprogram;

import java.util.Enumeration;
import java.util.Vector;

public class VectorDemo {
	public static void main(String[] args) {

        // Create Vector
        Vector<String> v = new Vector<String>();

        // 1. Add elements using add() and addElement()
        v.add("Hari");
        v.add("Sham");
        v.addElement("John");
        v.addElement("Ravi");

        // 2. Print all elements
        System.out.println("Vector Elements: " + v);

        // 3. Check size and capacity
        System.out.println("\nSize of Vector: " + v.size());

        System.out.println("Capacity of Vector: " + v.capacity());

        // 4. Check elements using contains()
        System.out.println("\nContains 'John': " + v.contains("John"));

        // 5. Iterate using Enumeration
        System.out.println("\nUsing Enumeration:");

        Enumeration<String> e = v.elements();

        while (e.hasMoreElements()) {
            System.out.println(e.nextElement());
        }

        // 6. Print firstElement and lastElement
        System.out.println("\nFirst Element: " + v.firstElement());

        System.out.println("Last Element: " + v.lastElement());

        // 7. Replace element using set()
        v.set(3, "Ram");

        System.out.println("\nAfter set(3,\"Ram\"): " + v);

        // 8. removeElement()
        v.removeElement("Sham");

        System.out.println("\nAfter removeElement(\"Sham\"): " + v);

        // removeElementAt()
        v.removeElementAt(1);

        System.out.println("\nAfter removeElementAt(1): " + v);

        // insertElementAt()
        v.insertElementAt("Amit", 1);

        System.out.println("\nAfter insertElementAt(\"Amit\",1): " + v);
    }
}
