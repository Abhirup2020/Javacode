package jvfirstprogram;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class SingletonCollectionsDemo {
	public static void main(String[] args) {

        // Create Singleton List
        List<String> list =
                Collections.singletonList("Ram");

        // Create Singleton Set
        Set<Integer> set =
                Collections.singleton(100);

        // Create Singleton Map
        Map<Integer, String> map =
                Collections.singletonMap(101, "Hari");

        // Display Collections
        System.out.println("Singleton List : " + list);
        System.out.println("Singleton Set  : " + set);
        System.out.println("Singleton Map  : " + map);

        // Try modifying Singleton List
        try {

            list.add("Sham");
        }

        catch (UnsupportedOperationException e) {

            System.out.println(
                    "Cannot modify Singleton List");
        }

        // Try modifying Singleton Set
        try {

            set.add(200);
        }

        catch (UnsupportedOperationException e) {

            System.out.println(
                    "Cannot modify Singleton Set");
        }

        // Try modifying Singleton Map
        try {

            map.put(102, "John");
        }

        catch (UnsupportedOperationException e) {

            System.out.println(
                    "Cannot modify Singleton Map");
        }
    }
}
