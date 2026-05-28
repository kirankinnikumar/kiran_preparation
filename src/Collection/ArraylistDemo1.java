package Collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;


/*

Collection Notes :


1. Collection framework
2. Collection(Interface)
3. Collections (class) - class available in java.util package (this is having some inbuilt methods using these methods we can perform certain operations on collection Interface)

A Collection in Java is an object that represents a group of elements (objects) stored.
A group of elements which represents group of entity (Eg : group of elements are combined in a single entity)


Advantages of collection over Array : 
Array :
	1. Not growable in nature
	2. Can store only homogeneous data
	3. There is no underlaying data structure (which means don’t have any inbuilt methods)

Collection : 
	1. Growable in nature
	2. Can store both homogeneous & heterogeneous data
	3. There is a underlaying data structure (we have some inbuilt methods)



Collection is an interface which derive some methods

Collection structure is as below
Collection framework 
a) Collection(I)
	1. List(I)
	2. Set(I)
	3. Queue(I)
b) Map(I) (it’s a different Interface)
	1. Hashmap
	2. LinkedHashmap
	3. HashTable


In collection we have different methods
1. add(object O)
2. addAll(collection C)
3. remove(object O)
4. removeAll(collection C)
5. retainAll(collection c)
6. Clear()
7. IsEmpty()
8. Size()
9. Contains(Object O)
10.ContainsAll(Collection C)



1. List (I)
* List is a child of collection(I)
* Insertion order is preserved
* Duplicated are allowed

2. Set(I) ——> It’s divided into (HashSet and LinkedHashSet)
* Insertion order is not preserved
* Duplicated are not allowed

3. Queue(I)
* Priority Queue
* LinkedList Queue


 */

/*
when to go for ArrayList 
1. when there is more number of retrievals of elements then will go for ArrayList
2. data will be stored in array format in ArrayList
3. when we want to fetch the data from the array list we can fetch it through the indexing value 
it will directly go to that indexing value and fetch the information from that index
so it will be faster.


when will not go for ArrayList
1. when we have more insertion and deletion action of the elements then we should not go for ArrayList
2. why means if you add element to the arrayList then the next values will be shifted to the next indexes
if we have more data in an ArrayLsit then it will take lot of time to shift the data to the next indexes. 

*/

public class ArraylistDemo1 {

	public static void main(String[] args) {
		
		/* theory
		ArrayList - is class which is implemented List interface
		1) Heterogenious data - allowed
		2) Insertion order- preserved (Index)
		3) Duplicate elements -- allowed
		4) multiple nulls -- allowed
		5) ArrayList will allocate 10 default locations at the initial stage later it will grow if we add the data
		6) After filling the 10 elements into an arrayList if we add 11 element then the new object will be created 
		with 11th element and the old object which is created by default 10 memory location will be eligible for the
		garbage collection
		*/
		
		//Declaration of arraylist
//		ArrayList a=new ArrayList();							/*normal declaration of an ArrayList can store heterogenioun data*/
//		ArrayList <Integer> al = new ArrayList<Integer>(); 		/*to store only integer data type(homogeneous)*/
//		ArrayList <String> al = new ArrayList<String>(); 		/*to store only String data type(homogeneous)*/
//		ArrayList <Obj> al = new ArrayList<Obj>(); 				/*to store only obj object data type*/
		List al = new ArrayList();								/*Arraylist object creation with interface, List is a class implemented by ArrayList class  so arraylist object can be stored in parent variable type*/  
		//ArrayList will allocate 10 default locations at the initial stage later it will grow if we add the data
		
//		Adding data to the array list
		al.add("Kiran");
		al.add("K");
		al.add("20");
		al.add("true");
		al.add("2.1");
		//al.add(null);
		
//		printing the arraylist
		System.out.println(al); //[Kiran, K, 20, true, 2.1]
		
//		Size()
		System.out.println("Number of elements in array list is "+ al.size()); //5

//		remove()
		al.remove(1);
		System.out.println("Removing K from the collection "+ al); // [Kiran, 20, true, 2.1]
		
	
//		insert a new element
		al.add(1, "Meghana");//index is provided to add on particular index and the remaining values will be moved to next positions
        System.out.println("Adding new Object ie:Meghana "+ al);

//		Retrieve specific element
        System.out.println("reterive specific element "+al.get(1));
        
//		change element/replace
        al.set(3, "me");
        System.out.println("change element/replace "+al);
        
//		Search - contains() -returns true / false
        System.out.println(al.contains("Meghana"));//true
        System.out.println(al.contains("Meg"));//false
        
//		isEmpty()
        System.out.println("check arraylist is empty or not "+al.isEmpty());
        
        System.out.println(al.size());
        
//		USing for loop        
        for(int i=0;i<al.size();i++)
        {
        	System.out.println(al.get(i)); // [Kiran, Meghana, 20, me, 2.1]
        	
        }
        
//		using for each loop
        for(Object x:al) 
        {
          System.out.println(x); // [Kiran, Meghana, 20, me, 2.1]
            	
        }
        
//		using iterator
        /*
         * iterator will work for only collections
         * can use for all collections
         * it's an in built method
         * import from java.util
         * hasNext() is a method will check the 1st element is present or not in the arraylist 
         * hasNext() this will return boolean value
         * next() will return the next iteration value from an arraylist
         */
        Iterator it = al.iterator();
        while(it.hasNext())
        {
        	System.out.println(it.next());
        }
        
//		remove multiple elements in a arraylist at a time
//      add all the elements which need to be removed to another arraylist and use remove all method and pass the 2nd array list
        List secarry=new ArrayList();
        secarry.add("20");
        secarry.add("2.1");
        System.out.println(secarry);
        al.removeAll(secarry);
        System.out.println("printing al array list after removal "+ al);//[Kiran, Meghana, me]

        // clear() - if you need to remove all the element in arraylist use clear method
        al.clear();
        System.out.println("after clearing the collection "+al);//[]
        System.out.println(al.isEmpty());//true
        
   }	
}
