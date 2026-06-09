package jvfirstprogram;

import java.util.HashMap;
import java.util.Map;

public class MapDemo {

	 public static void main(String[] args) {

	        // 1. Map using Integer and String
	        Map<Integer, String> map1 = new HashMap<Integer, String>();

	        map1.put(101, "Ram");
	        map1.put(102, "Sham");
	        map1.put(103, "Hari");

	        // 2. Map using String and Double
	        Map<String, Double> map2 = new HashMap<String, Double>();

	        map2.put("Math", 85.5);
	        map2.put("Science", 90.0);
	        map2.put("English", 76.5);

	        // 3. Map using Integer and Character
	        Map<Integer, Character> map3 = new HashMap<Integer, Character>();

	        map3.put(1, 'A');
	        map3.put(2, 'B');
	        map3.put(3, 'C');

	        // 4. Map using String and Boolean
	        Map<String, Boolean> map4 = new HashMap<String, Boolean>();

	        map4.put("Java", true);
	        map4.put("Python", false);
	        map4.put("C++", true);

	        // Print all Maps
	        System.out.println("Map<Integer, String>:");
	        System.out.println(map1);

	        System.out.println("\nMap<String, Double>:");
	        System.out.println(map2);

	        System.out.println("\nMap<Integer, Character>:");
	        System.out.println(map3);

	        System.out.println("\nMap<String, Boolean>:");
	        System.out.println(map4);
	    }
}
