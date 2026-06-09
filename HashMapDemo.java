package jvfirstprogram;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {
	   public static void main(String[] args) {

	        // Create HashMap of Employee ID and Employee Name
	        HashMap<Integer, String> emp = new HashMap<Integer, String>();

	        // Add elements using put()
	        emp.put(101, "Ram");
	        emp.put(102, "Sham");
	        emp.put(103, "Hari");

	        System.out.println("After put(): " + emp);

	        // Add element using putIfAbsent()
	        emp.putIfAbsent(104, "John");

	        System.out.println("\nAfter putIfAbsent(): " + emp);

	        // Create another HashMap
	        HashMap<Integer, String> emp2 = new HashMap<Integer, String>();

	        emp2.put(105, "Ravi");
	        emp2.put(106, "Amit");

	        // Copy elements using putAll()
	        emp.putAll(emp2);

	        System.out.println("\nAfter putAll(): " + emp);

	        // Remove an element
	        emp.remove(102);

	        System.out.println("\nAfter remove(102): " + emp);

	        // containsKey()
	        System.out.println("\nContains Key 101: "
	                + emp.containsKey(101));

	        // containsValue()
	        System.out.println("Contains Value Hari: "
	                + emp.containsValue("Hari"));

	        // get()
	        System.out.println("\nEmployee Name for ID 103: "
	                + emp.get(103));

	        // size()
	        System.out.println("\nSize of Map: " + emp.size());

	        // Traversal using keySet()
	        System.out.println("\nUsing keySet():");

	        for (Integer key : emp.keySet()) {
	            System.out.println(key);
	        }

	        // Traversal using values()
	        System.out.println("\nUsing values():");

	        for (String value : emp.values()) {
	            System.out.println(value);
	        }

	        // Traversal using entrySet()
	        System.out.println("\nUsing entrySet():");

	        for (Map.Entry<Integer, String> entry : emp.entrySet()) {
	            System.out.println(entry.getKey()
	                    + " -> " + entry.getValue());
	        }

	        // clear()
	        emp.clear();

	        System.out.println("\nAfter clear(): " + emp);

	        // isEmpty()
	        System.out.println("Is Map Empty: "
	                + emp.isEmpty());
	    }

}
