package Collection;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/**
HashSet --> a class implemented Set interface
1)Heterogeneous data ---> allowed
2)Insertion order --> Not preserved (Index not supported) (due to this we will not have get method in this)
3)Duplicate elements --> Not Allowed
4)Multiple nulls Not allowed/ only single null is allowed
5)If we need to access any specific data we need to Convert hashset 
to ArrayList and do access specific data by using array index
6)Elements will be inserted to the Hashset using hashcode concept
7)All the elements will be stored in the random order(no indexing) (searching of the element will more fast in HashSet)
8)16 default locations will be allocated at the initial stage later the storage will be growing based on the elements added to the hashSet
9)Load factor/Fill ratio is 0.75
10) as soon as the 75% of the memory from the 16 location is filled it will go and create new object with more size
and the older object will be eligible for garbage collection
11) we can define the memory location and load factor at the initial stage of object creation 
ex1: HashSet myset= new HashSet(100); // this will create 100 memory locations instead of 16 memories
ex2: HashSet myset= new HashSet(100,0.85); // this will create 100 memory locations instead of 16 
memories and 85% load factor instead of 75%
12) Sorting and shuffling is not possible in hashmap since the data is stored in random order
**/

public class HashsetDemo1 
{ 
	
	public static void main(String[] args) {

// Declaration 
			HashSet myset= new HashSet();//16 default locations will be allocated at the initial stage later the storage will be growing
			//	Set myset= new HashSet();
			//	HashSet <String>myset= new HashSet<String>();
	
// Adding element to hashset
			myset.add(100);
			myset.add(2.0);
			myset.add("Kiran");
			myset.add('K');
			myset.add(true);
			myset.add(null);
			myset.add(null);
			myset.add("Kiran");
			
// Print Hashset
			
			System.out.println(myset);//[2.0, null, Kiran, 100, K, true] 
			//duplicates are removed in the output
			//Insertion order is not preserved
			
// Size of hashset
			System.out.println("Size of hashset is "+myset.size());//Size of hashset is 6
			
// remove element from hashset (By using the value only we need to remove because indexing is not there)
			myset.remove("Kiran");
			System.out.println("After removing Kiran"+ myset);// After removing Kiran[2.0, null, 100, K, true]

			// Insertion element - Not possible
			
			// Access specific element - Not possible	
			
// Convert hashset to Array list and do access specific data
			
			ArrayList newlist= new ArrayList(myset);
			System.out.println(newlist);//[2.0, null, 100, K, true]
			System.out.println(newlist.get(3));//K
			
			
// Read all elements using for each loop (through normal for loop is not possible since index is not there)
			
			
			for(Object x: myset) 
			{
				System.out.println(x);
			}
			System.out.println("for each loop execution is done");

			
// Read all elements using iterator
			
			Iterator <Object> it=myset.iterator();
			
			while(it.hasNext()) 
			{
			System.out.println(it.next());
			}
			System.out.println("iterator loop execution is done ");
			
// Clear all the values from hashset
			
			myset.clear();
			System.out.println("after clearing hashset "+myset.isEmpty());//true
			
   }
}


