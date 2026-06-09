package jvfirstprogram;

import java.util.Iterator;
import java.util.PriorityQueue;

public class PriorityQueueDemo {
	public static void main(String[] args) {

        PriorityQueue<Integer> pq = new PriorityQueue<Integer>();

        // add()
        pq.add(30);
        pq.add(10);
        pq.add(20);

        System.out.println("After add(): " + pq);

        // offer()
        pq.offer(40);
        System.out.println("After offer(): " + pq);

        // peek()
        System.out.println("peek(): " + pq.peek());

        // element()
        System.out.println("element(): " + pq.element());

        // iterator()
        System.out.println("\nUsing Iterator:");

        Iterator<Integer> itr = pq.iterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        // contains()
        System.out.println("\ncontains(20): "
                + pq.contains(20));

        // size()
        System.out.println("size(): "
                + pq.size());

        // poll()
        System.out.println("\npoll(): "
                + pq.poll());

        System.out.println("After poll(): "
                + pq);

        // remove()
        System.out.println("\nremove(): "
                + pq.remove());

        System.out.println("After remove(): "
                + pq);

        // clear()
        pq.clear();

        System.out.println("\nAfter clear(): "
                + pq);

        // isEmpty()
        System.out.println("isEmpty(): "
                + pq.isEmpty());
    }
}
