package Collection;

import java.util.LinkedHashSet;

/*
 every thing remains same as hashset class but only difference is insertion 
 order is preserved in LinkedHashset 
  
 */

public class LinkedHashSetDemo1 {

	public static void main(String[] args) {
		LinkedHashSet lset = new LinkedHashSet();
		lset.add(600);
		lset.add(200);
		lset.add(300);
		lset.add(400);
		lset.add(500);

		System.out.println(lset);
	}

}
