package jvfirstprogram;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class IteratorListIteratorDemo {

	public static void main(String[] args) {

        // Create ArrayList
        ArrayList<String> empList = new ArrayList<String>();

        // Add employee names
        empList.add("Ram");
        empList.add("Sham");
        empList.add("Hari");
        empList.add("John");

        // 1. Iterator - Forward Direction
        System.out.println("Using Iterator (Forward):");

        Iterator<String> itr = empList.iterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        // 2. ListIterator - Forward Direction
        System.out.println("\nUsing ListIterator (Forward):");

        ListIterator<String> litr = empList.listIterator();

        while (litr.hasNext()) {
            System.out.println(litr.next());
        }

        // 2. ListIterator - Backward Direction
        System.out.println("\nUsing ListIterator (Backward):");

        while (litr.hasPrevious()) {
            System.out.println(litr.previous());
        }

        // 3. Add new element using add()
        litr.add("Ravi");

        System.out.println("\nAfter add():");
        System.out.println(empList);

        // 4. Replace element using set()
        empList.set(1, "Amit");

        System.out.println("\nAfter set():");
        System.out.println(empList);

        // 5. Remove element using remove()
        empList.remove("Hari");

        System.out.println("\nAfter remove():");
        System.out.println(empList);
    }
}
