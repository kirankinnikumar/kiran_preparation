package Collection;

import java.util.HashSet;

public class HashSetDemo2 {

	public static void main(String[] args) {
		HashSet<Integer> evnnum=new HashSet<Integer>();
		evnnum.add(2);
		evnnum.add(4);
		evnnum.add(6);

		System.out.println(evnnum);//[2, 4, 6]
		
		//addAll()
		HashSet<Integer> myset=new HashSet<Integer>();
		myset.addAll(evnnum);
		System.out.println(myset);//[2, 4, 6]
		myset.add(10);
		System.out.println(myset);//[2, 4, 6, 10]
		
		//removeAll()
		myset.removeAll(evnnum);
		System.out.println(myset);//[10]
	}

}
