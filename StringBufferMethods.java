package jvfirstprogram;

public class StringBufferMethods {
	
	 public static void main(String[] args) {

	        // Create StringBuffer object
	        StringBuffer sb = new StringBuffer("Java");

	        // 1. capacity()
	        System.out.println("1. Capacity: " + sb.capacity());

	        // 2. append()
	        sb.append(" Programming");
	        System.out.println("\n2. After append(): " + sb);

	        // 3. replace()
	        sb.replace(5, 16, "Language");
	        System.out.println("\n3. After replace(): " + sb);

	        // 4. insert()
	        sb.insert(5, "Core ");
	        System.out.println("\n4. After insert(): " + sb);

	        // 5. reverse()
	        sb.reverse();
	        System.out.println("\n5. After reverse(): " + sb);

	        // Reverse again to restore original
	        sb.reverse();

	        // 6. delete()
	        sb.delete(5, 10);
	        System.out.println("\n6. After delete(): " + sb);
	    }

}
