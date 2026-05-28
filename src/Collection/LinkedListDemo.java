package Collection;

import java.util.Iterator;
import java.util.LinkedList;

/*
 * main difference between linkedlist and array list is the architecture and all other things remains same but we have some extra methods in linkedlist
when to go for LinkedList 
	 1. when there is more number of insertion and deletion of elements actions are 
	 happening then will go for linkedlist
	 2. data will be stored in Node format in List which will have 3parts 
	 (Previous node address[actually this will not exist], element, next element address)
	 3. when ever we add new element to the Linked list it will create new memory and 
	 store the previous and next element address and create new link the connection to it's position
	 due to this reason the deletion and addition of the elements will be faster in the linked list
when will not go for linkedList
	 1. when we have more retrieval of the elements we should not go for linkedList
	 2. why means if you want to fetch the 3rd index it will not go to the 3rd index 
	 directly and fetch the element, instead of that it will go to 1st index and traverse 
	 through all the elements until it's find the 3rd index 
	 (this tracking will happen based on the address saved in each nodes)
	 due to which the fetching will take more time.

 */

/*
Nodes Concept in LinkedList :

A node is the basic building block of a linked list. Each node has two parts:
1. Data → the actual value
2. Next → reference (pointer) to the next node
Will have head and tail for this linked list starting node is called as head and the ending node is called as tail tail node will have Null values which means ending of the Linkedlist

Key Points to Remember
* Nodes are not stored continuously in memory (unlike arrays)
* Each node knows only the next node
* Last node always points to NULL
 */


public class LinkedListDemo {


	public static void main(String[] args) {
		
		LinkedList l =new LinkedList();
		
		l.add(1996);
		l.add(1996.8);
		l.add('K');
		l.add("Kiran");
		l.add(true);
		l.add(null);
		System.out.println(l);
		
		//size of Linked list 
		System.out.println("size of Linked list "+l.size());
		
		//remove element 
		l.remove(2);//passing index
		
		System.out.println("after removing the element "+l);//[1996, 1996.8, Kiran, true, null]
		
		//inserting/adding element in middle of linked list
		l.add(1,"Java");
		System.out.println("after inserting the element JAVA "+l); // [1996, Java, 1996.8, Kiran, true, null]
		
		
		//retrieving value or object
		System.out.println(l.get(1));//Java
		
		//change the existing value
		l.set(1, "Python");
		System.out.println(l);
		
		
		//contains 
		System.out.println(l.contains("Java"));//false
		System.out.println(l.contains("Python"));//true

		//isEmpty
		System.out.println(l.isEmpty());//false
		
		//reading data from LL using for loop
		System.out.println("reading data from LL using for loop");
		for(int i=0;i<l.size();i++) {
			System.out.println(l.get(i));
		}
		
		// reading data from LL using for each loop
		System.out.println("reading data from LL using for each loop");
		for (Object e : l) {
			System.out.println(e);
		}
		
		// reading data from LL using Iterator method
		System.out.println("reading data from LL using Iterator method");
		
		Iterator It=l.iterator();
		while(It.hasNext()) {
			System.out.println(It.next());
		}	

	}

}
