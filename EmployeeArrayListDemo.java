package jvfirstprogram;

import java.util.ArrayList;
import java.util.Collections;

public class EmployeeArrayListDemo {

	 public static void main(String[] args) {

	        // 1. Create ArrayList of employee names
	        ArrayList<String> empNames = new ArrayList<String>();

	        // 2. Add 5 employee names
	        empNames.add("Ram");
	        empNames.add("Sham");
	        empNames.add("Hari");
	        empNames.add("Amit");
	        empNames.add("John");

	        // 3. Print all names
	        System.out.println("Employee Names:");
	        System.out.println(empNames);

	        // 4. Sort names alphabetically
	        Collections.sort(empNames);

	        System.out.println("\nAfter Sorting:");
	        System.out.println(empNames);

	        // 5. Reverse names
	        Collections.reverse(empNames);

	        System.out.println("\nAfter Reversing:");
	        System.out.println(empNames);

	        // 6. Check contains()
	        System.out.println("\nContains 'Hari': "
	                + empNames.contains("Hari"));

	        // 7. Shuffle names
	        Collections.shuffle(empNames);

	        System.out.println("\nAfter Shuffle:");
	        System.out.println(empNames);

	        // Create salary collection
	        ArrayList<Integer> salary = new ArrayList<Integer>();

	        salary.add(25000);
	        salary.add(40000);
	        salary.add(18000);
	        salary.add(50000);
	        salary.add(32000);

	        System.out.println("\nSalary Collection:");
	        System.out.println(salary);

	        // Maximum salary
	        System.out.println("\nMaximum Salary: "
	                + Collections.max(salary));

	        // Minimum salary
	        System.out.println("Minimum Salary: "
	                + Collections.min(salary));
	    }
}
