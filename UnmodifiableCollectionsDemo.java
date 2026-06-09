package jvfirstprogram;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class UnmodifiableCollectionsDemo {
	  public static void main(String[] args) {

	        // Create normal List
	        List<String> list = new ArrayList<String>();
	        list.add("Ram");
	        list.add("Sham");
	        list.add("Hari");

	        // Create normal Set
	        Set<Integer> set = new HashSet<Integer>();
	        set.add(10);
	        set.add(20);
	        set.add(30);

	        // Create normal Map
	        Map<Integer, String> map = new HashMap<Integer, String>();
	        map.put(101, "Ram");
	        map.put(102, "Sham");
	        map.put(103, "Hari");

	        // Create unmodifiable collections
	        List<String> unmodifiableList =
	                Collections.unmodifiableList(list);

	        Set<Integer> unmodifiableSet =
	                Collections.unmodifiableSet(set);

	        Map<Integer, String> unmodifiableMap =
	                Collections.unmodifiableMap(map);

	        // Display collections
	        System.out.println("Unmodifiable List : "
	                + unmodifiableList);

	        System.out.println("Unmodifiable Set : "
	                + unmodifiableSet);

	        System.out.println("Unmodifiable Map : "
	                + unmodifiableMap);

	        // Try modifying List
	        try {
	            unmodifiableList.add("John");
	        }
	        catch (UnsupportedOperationException e) {
	            System.out.println(
	                    "Cannot modify Unmodifiable List");
	        }

	        // Try modifying Set
	        try {
	            unmodifiableSet.add(40);
	        }
	        catch (UnsupportedOperationException e) {
	            System.out.println(
	                    "Cannot modify Unmodifiable Set");
	        }

	        // Try modifying Map
	        try {
	            unmodifiableMap.put(104, "John");
	        }
	        catch (UnsupportedOperationException e) {
	            System.out.println(
	                    "Cannot modify Unmodifiable Map");
	        }
	    }
}
