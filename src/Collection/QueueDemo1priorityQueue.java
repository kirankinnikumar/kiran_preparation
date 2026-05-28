package Collection;

import java.util.Iterator;
import java.util.PriorityQueue;

/*
Queue 
To add element we have 2 methods 
1. add() -> give Exception (Returns Head element, if empty returns NoSuchElementException).
2. offer() -> give null (Returns Head element, if empty returns null).
both will add the element to the queue but the different is when the queue is 
empty both will give different results

To read element we have 2 methods 
1. element() ->
2. peek() ->
both will read the head element from the Queue but if the Queue is empty then both will give different result

* Queues work on FIFO (First-In-First-Out) principle
* Queue will have 2 parts head and tail, 
head element is ready for processing and we can add new elements to the tail section only
* the only difference between linked list and priority queue is Heterogenious data is not allowed in PriorityQueue


1) Heterogenious data - Not-allowed
2) Indexing not present -- Not-present instead of that the data will be stored based on priority
3) Duplicate elements -- allowed
4) multiple nulls -- Not-allowed
 
 */

/* theory
Queues - is Interface which is implemented by priority 
priorityQueue(c) and Linkedlist(c)
In Queues we have 
1) DeQueue (I)
2) Blocking Queue (I)
3) Blocking DQueue (I)
*/


public class QueueDemo1priorityQueue {

	public static void main(String[] args) {
		PriorityQueue q=new PriorityQueue();
		
		//Adding element add() and offer() 
		q.add('A');
		q.add('B');
		q.add('C');
		q.offer('C');//adding duplicate
		//q.offer(100);//Heterogenious data not allowed
		
		System.out.println(q);//[A, B, C, C] insertion order preserved and duplicates are allowed
		
		//get head element element() & peek()
		System.out.println(q.element());//A return Head element , if empty returns NoSuchElementException		
		System.out.println(q.peek());//A return Head element , if empty returns null
		
		
		//return and remove element from Queue
		System.out.println(q.remove());//A return A and removed Head element from the Queue
		System.out.println(q);//[B, C, C]
		
		
		System.out.println(q.poll());//B return B and removed Head element from the Queue
		System.out.println(q);//[C, C]
		
		Iterator it=q.iterator();
		while(it.hasNext()) 
		{
			System.out.println(it.next());
		}
		
		for(Object obj:q) {
			System.out.println(obj);
			
		}
		
	}

}
  