package jvfirstprogram;

import java.util.LinkedList;

public class LinkedListDemo {
	 public static void main(String[] args) {

	        LinkedList<String> list = new LinkedList<String>();

	        // add()
	        list.add("Ram");
	        list.add("Sham");
	        list.add("Hari");

	        System.out.println("After add(): " + list);

	        // get()
	        System.out.println("get(1): " + list.get(1));

	        // addFirst()
	        list.addFirst("John");
	        System.out.println("After addFirst(): " + list);

	        // addLast()
	        list.addLast("Ravi");
	        System.out.println("After addLast(): " + list);

	        // getFirst()
	        System.out.println("getFirst(): " + list.getFirst());

	        // getLast()
	        System.out.println("getLast(): " + list.getLast());

	        // removeFirst()
	        list.removeFirst();
	        System.out.println("After removeFirst(): " + list);

	        // removeLast()
	        list.removeLast();
	        System.out.println("After removeLast(): " + list);

	        // offer()
	        list.offer("Amit");
	        System.out.println("After offer(): " + list);

	        // peek()
	        System.out.println("peek(): " + list.peek());

	        // poll()
	        System.out.println("poll(): " + list.poll());
	        System.out.println("After poll(): " + list);
	    }
}
