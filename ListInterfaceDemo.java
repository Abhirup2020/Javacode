package jvfirstprogram;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ListInterfaceDemo {

	public static void main(String[] args) {

        // Create List using ArrayList
        List<Integer> empIds = new ArrayList<Integer>();

        // 1. Add employee IDs
        empIds.add(101);
        empIds.add(102);
        empIds.add(103);
        empIds.add(104);

        System.out.println("After add(): " + empIds);

        // 2. Add one ID at index 1
        empIds.add(1, 150);

        System.out.println("\nAfter add(index, element): " + empIds);

        // 3. Remove one employee ID
        empIds.remove(Integer.valueOf(103));

        System.out.println("\nAfter remove(): " + empIds);

        // 4. Check whether an ID is present
        System.out.println("\nContains 102: " + empIds.contains(102));

        // 5. Iterate using Iterator
        System.out.println("\nUsing Iterator:");

        Iterator<Integer> itr = empIds.iterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        // Iterate using ListIterator
        System.out.println("\nUsing ListIterator (Forward):");

        ListIterator<Integer> litr = empIds.listIterator();

        while (litr.hasNext()) {
            System.out.println(litr.next());
        }

        // 6. get() method
        System.out.println("\nElement at index 2: " + empIds.get(2));

        // 7. Final Result
        System.out.println("\nFinal List: " + empIds);
    }
}
