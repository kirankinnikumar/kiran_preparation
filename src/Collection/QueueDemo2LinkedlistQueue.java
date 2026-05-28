package Collection;

import java.util.Iterator;
import java.util.LinkedList;

/*
1) Heterogenious data -- allowed
2) Indexing -- present because it's implementing the list interface  and also the data will be stored based on priority
3) Duplicate elements -- allowed
4) multiple nulls -- allowed
 
 */
public class QueueDemo2LinkedlistQueue {

	public static void main(String[] args) {

		LinkedList q=new LinkedList();
		
		//Adding element add() and offer() 
		q.add('A');
		q.add('B');
		q.add('C');
		q.offer('C');//adding duplicate
		q.offer(100);//Heterogenious data allowed
		
		System.out.println(q);//[A, B, C, C, 100] insertion order preserved and duplicates are allowed
		
		//get head element element() & peek()
		System.out.println(q.element());//A return Head element , if empty returns NoSuchElementException		
		System.out.println(q.peek());//A return Head element , if empty returns null
		
		
		//return and remove element from Queue
		System.out.println(q.remove());//A return A and removed Head element from the Queue
		System.out.println(q);//[B, C, C,100]
		
		
		System.out.println(q.poll());//B return B and removed Head element from the Queue
		System.out.println(q);//[C, C, 100]
		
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

