package jvfirstprogram;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class SynchronizedCollectionsDemo {
	 public static void main(String[] args) {

	        // 1. Synchronized List
	        List<String> list =
	                Collections.synchronizedList(new ArrayList<String>());

	        list.add("Ram");
	        list.add("Sham");
	        list.add("Hari");

	        System.out.println("Synchronized List:");

	        synchronized (list) {

	            Iterator<String> itr = list.iterator();

	            while (itr.hasNext()) {

	                System.out.println(itr.next());
	            }
	        }

	        // 2. Synchronized Set
	        Set<Integer> set =
	                Collections.synchronizedSet(new HashSet<Integer>());

	        set.add(10);
	        set.add(20);
	        set.add(30);

	        System.out.println("\nSynchronized Set:");

	        synchronized (set) {

	            Iterator<Integer> itr = set.iterator();

	            while (itr.hasNext()) {

	                System.out.println(itr.next());
	            }
	        }

	        // 3. Synchronized Map
	        Map<Integer, String> map =
	                Collections.synchronizedMap(new HashMap<Integer, String>());

	        map.put(101, "Ram");
	        map.put(102, "Sham");
	        map.put(103, "Hari");

	        System.out.println("\nSynchronized Map:");

	        synchronized (map) {

	            Iterator<Map.Entry<Integer, String>> itr =
	                    map.entrySet().iterator();

	            while (itr.hasNext()) {

	                Map.Entry<Integer, String> entry = itr.next();

	                System.out.println(
	                        entry.getKey() + " -> " + entry.getValue());
	            }
	        }
	    }
}
