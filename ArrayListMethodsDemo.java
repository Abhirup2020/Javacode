package jvfirstprogram;

import java.util.ArrayList;

public class ArrayListMethodsDemo {

	public static void main(String[] args) {

        // Create ArrayList
        ArrayList<Integer> list1 = new ArrayList<Integer>();

        // 1. add(Integer e)
        list1.add(10);
        list1.add(20);
        list1.add(30);

        System.out.println("After add(): " + list1);

        // 2. add(int index, Integer element)
        list1.add(1, 15);

        System.out.println("After add(index, element): " + list1);

        // Create another ArrayList
        ArrayList<Integer> list2 = new ArrayList<Integer>();

        list2.add(40);
        list2.add(50);

        // 3. addAll(collection)
        list1.addAll(list2);

        System.out.println("After addAll(): " + list1);

        // 4. contains(Object)
        System.out.println("Contains 20: " + list1.contains(20));

        // 5. containsAll()
        System.out.println("Contains All list2: " + list1.containsAll(list2));

        // 6. remove(int index)
        list1.remove(2);

        System.out.println("After remove(index): " + list1);

        // 7. remove(Object)
        list1.remove(Integer.valueOf(40));

        System.out.println("After remove(object): " + list1);

        // 8. removeAll(collection)
        list1.removeAll(list2);

        System.out.println("After removeAll(): " + list1);

        // 9. get()
        System.out.println("Element at index 1: " + list1.get(1));

        // 10. equals()
        ArrayList<Integer> list3 = new ArrayList<Integer>();

        list3.add(10);
        list3.add(15);

        System.out.println("list1 equals list3: " + list1.equals(list3));

        // 11. isEmpty()
        System.out.println("Is list1 empty: " + list1.isEmpty());

        // 12. clear()
        list1.clear();

        System.out.println("After clear(): " + list1);

        System.out.println("Is list1 empty after clear: " + list1.isEmpty());
    }
}
