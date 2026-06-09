package jvfirstprogram;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class EmployeeHashMapDemo {

	 public static void main(String[] args) {

	        // Create HashMap of Employee ID and Employee Name
	        HashMap<Integer, String> emp = new HashMap<Integer, String>();

	        // Add employee records using put()
	        emp.put(101, "Ram");
	        emp.put(102, "Sham");
	        emp.put(103, "Hari");
	        emp.put(104, "John");

	        // Print all employee details
	        System.out.println("Employee Details:");
	        System.out.println(emp);

	        // Iterate all employee IDs using keySet() and for-each loop
	        System.out.println("\nEmployee IDs:");

	        for (Integer id : emp.keySet()) {
	            System.out.println(id);
	        }

	        // Iterate all employee names using values() and for-each loop
	        System.out.println("\nEmployee Names:");

	        for (String name : emp.values()) {
	            System.out.println(name);
	        }

	        // Iterate all key-value pairs using entrySet() and for-each loop
	        System.out.println("\nEmployee ID and Name:");

	        for (Map.Entry<Integer, String> entry : emp.entrySet()) {
	            System.out.println(entry.getKey() + " -> " + entry.getValue());
	        }

	        // Iterate key-value pairs using Iterator
	        System.out.println("\nUsing Iterator:");

	        Iterator<Map.Entry<Integer, String>> itr =
	                emp.entrySet().iterator();

	        while (itr.hasNext()) {
	            Map.Entry<Integer, String> entry = itr.next();

	            System.out.println(entry.getKey()
	                    + " -> " + entry.getValue());
	        }
	    }
}
