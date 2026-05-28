package Collection;

import java.util.Collections;
import java.util.LinkedList;

public class LinkedListDemo2 {

	public static void main(String[] args) {
		LinkedList L1=new LinkedList();
		L1.add('Z');
		L1.add('B');
		L1.add('Y');
		L1.add('X');
		L1.add('P');
		L1.add('O');
		
		System.out.println(L1);
		
		LinkedList L2=new LinkedList();
		
		//addall
		L2.addAll(L1);
		System.out.println(L2);

		//removeall
		L2.removeAll(L1);
		System.out.println(L2);
		
		//Sort()
		System.out.println("Before sorting "+L1);//[Z, B, Y, X, P, O]
		Collections.sort(L1);
		System.out.println("After sorting "+L1);//[B, O, P, X, Y, Z]
		
		//reverse order
		Collections.sort(L1,Collections.reverseOrder());
		System.out.println("after reversing "+L1);
		
		//shuffling
		Collections.shuffle(L1);
		System.out.println("After shuffeling "+L1);
		
	}

}
