package Collection;

import java.util.LinkedList;

public class LinkedListDemo3 {

	public static void main(String[] args) {

		/*
		 * we have some additional methods in linkedlist which is derived from Deque
		 * LinkedList has some additional methods because it also implements Deque,
		 * These methods are not available in ArrayList.
		 */
		LinkedList new_l = new LinkedList();
		new_l.add(199);
		new_l.add('B');
		new_l.add("Meghana");
		new_l.add(18.0);
		new_l.add("Kiran");
		System.out.println(new_l);

		// Adding the Element in starting of the linkedlist and ending of the linkedlist
		new_l.addFirst(123);
		new_l.addLast("abc");
		System.out.println("after adding the element in first and last posistion of the linkedlist");
		System.out.println(new_l);

		// Reading the 1st and last element from the linkedlist
		System.out.println("Reading the 1st and last element from the linkedlist");
		System.out.println(new_l.getFirst());
		System.out.println(new_l.getLast());

		// Removing the 1st and last element from the linkedlist
		System.out.println("Removing the 1st and last element from the linkedlist");
		new_l.removeFirst();
		System.out.println(new_l);
		new_l.removeLast();
		System.out.println(new_l);

	}

}
