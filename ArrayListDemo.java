package jvfirstprogram;

import java.util.ArrayList;

public class ArrayListDemo {

	 public static void main(String[] args) {

	        // ArrayList of Character
	        ArrayList<Character> charList = new ArrayList<Character>();

	        charList.add('A');
	        charList.add('B');
	        charList.add('C');

	        // ArrayList of Object
	        ArrayList<Object> objList = new ArrayList<Object>();

	        objList.add("Java");
	        objList.add(100);
	        objList.add(true);

	        // ArrayList of Float
	        ArrayList<Float> floatList = new ArrayList<Float>();

	        floatList.add(10.5f);
	        floatList.add(20.7f);
	        floatList.add(30.9f);

	        // Print ArrayLists
	        System.out.println("Character ArrayList: " + charList);

	        System.out.println("Object ArrayList: " + objList);

	        System.out.println("Float ArrayList: " + floatList);
	    }
}
