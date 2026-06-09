package jvfirstprogram;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionsMethodsDemo1 {
	public static void main(String[] args) {

        // fill()
        List<String> list1 = new ArrayList<String>();
        list1.add("A");
        list1.add("B");
        list1.add("C");

        Collections.fill(list1, "Java");
        System.out.println("After fill(): " + list1);

        // copy()
        List<String> source = new ArrayList<String>();
        source.add("Ram");
        source.add("Sham");
        source.add("Hari");

        List<String> dest = new ArrayList<String>();
        dest.add("X");
        dest.add("Y");
        dest.add("Z");

        Collections.copy(dest, source);
        System.out.println("After copy(): " + dest);

        // replaceAll()
        Collections.replaceAll(dest, "Hari", "John");
        System.out.println("After replaceAll(): " + dest);

        // rotate()
        Collections.rotate(dest, 1);
        System.out.println("After rotate(): " + dest);

        // disjoint()
        List<String> list2 = new ArrayList<String>();
        list2.add("A");
        list2.add("B");

        List<String> list3 = new ArrayList<String>();
        list3.add("X");
        list3.add("Y");

        System.out.println("disjoint(): "
                + Collections.disjoint(list2, list3));

        // addAll()
        Collections.addAll(list2, "P", "Q", "R");
        System.out.println("After addAll(): " + list2);
    }
}
