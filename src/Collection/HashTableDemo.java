package Collection;

import java.util.Hashtable;
import java.util.Map;

/*
* which ever the data structure following hashcode concept will have load factor 
* default capacity of this is 11, load factor is 0.75
* Hashtable doesn't allow null as a key and value
* Underlaying data structure is hashtable under this hashcode
* Insertion order will be not preserved where the underlaying data structure is hashcode used


* HashTable is synchronized
* one Thread allowed at a time
* Thread Safe
* Low/Poor performance
* Nulls cannot accept


*/

public class HashTableDemo {

	public static void main(String[] args) {
		//Hashtable t=new Hashtable(); // capacity is 11, load factor 0.75
		//Hashtable t=new(initial capacity); // create hashtable object with some capacity 
		//Hashtable t=new Hashtable(initial capacity, fill ratio/load factor);
		Hashtable <Integer, String> t=new Hashtable<Integer, String>();
		t.put(101, "Sherin");
		t.put(102, "Mahender");
		t.put(103, "Balaj");
		//t.put(null, "xyz");//NullPointerException , because null not allowed in key
		//t.put(104, null);//NullPointerException , because null not allowed in value
		
		System.out.println(t);//{103=Balaj, 102=Mahender, 101=Sherin}
		
		System.out.println(t.get(103));//Balaj
		
		t.remove(103);
		System.out.println(t);//{102=Mahender, 101=Sherin}
		
		System.out.println(t.containsKey(102));//true
		
		System.out.println(t.containsValue("Mahender"));//true
		System.out.println(t.containsValue("mahender"));//false , upper case is not matching
		System.out.println(t.isEmpty());//false
		System.out.println(t.keySet());//[102, 101]
		System.out.println(t.values());//[Mahender, Sherin]
		System.out.println(t.entrySet());//[102=Mahender, 101=Sherin]

		
		for(int k : t.keySet()) 
		{
			System.out.println(k+" "+t.get(k));			
		}
		
		
		//Entry specific methods
		//***********************
		
		for(Map.Entry entry : t.entrySet()) 
		{
			System.out.println(entry.getKey()+" "+entry.getValue());//getKey() and getValue() are the entry specific methods 
		}
	}

}
