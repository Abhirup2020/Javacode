package jvfirstprogram;

import java.util.ArrayList;
import java.util.Collections;

public class CollectionsMethodsDemo {
	 public static void main(String[] args) {

	        ArrayList<Integer> list = new ArrayList<Integer>();

	        list.add(50);
	        list.add(20);
	        list.add(40);
	        list.add(10);
	        list.add(30);
	        list.add(20);

	        System.out.println("Original List : " + list);

	        // 1. sort()
	        Collections.sort(list);
	        System.out.println("After sort() : " + list);

	        // 2. reverse()
	        Collections.reverse(list);
	        System.out.println("After reverse() : " + list);

	        // 3. shuffle()
	        Collections.shuffle(list);
	        System.out.println("After shuffle() : " + list);

	        // 4. max()
	        System.out.println("Maximum Element : "
	                + Collections.max(list));

	        // 5. min()
	        System.out.println("Minimum Element : "
	                + Collections.min(list));

	        // 6. swap()
	        Collections.swap(list, 0, 1);
	        System.out.println("After swap(0,1) : " + list);

	        // 7. binarySearch()
	        Collections.sort(list); // Must sort before binary search
	        int index = Collections.binarySearch(list, 30);

	        System.out.println("Index of 30 : " + index);

	        // 8. frequency()
	        int freq = Collections.frequency(list, 20);

	        System.out.println("Frequency of 20 : " + freq);
	    }
}
