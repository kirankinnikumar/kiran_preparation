 package Collection;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

/**
HashMap ---> a class implemented Map interface
Data can be stored in the form of key, value pairs.
Key is unique. But we can have duplicate values.
Insertion order not preserved(Index not followed)
should import from java.util package
if we are trying to add new value for the existing key then the new value will get update to the existing key
every key and value pair is called as entry
HashTable is the under-laying data structure for hashMap
null key is allowed only once
null values we can have multiple values
search is very faster in hashMap
Heterogeneous data can be added


* Hashmap is non-synchronized
* Multiple threads allowed at a time
* Not Thread Safe
* Performance faster
* Nulls be accepted in both (key and values)

**/
public class HashmapDemo {

	public static void main(String[] args) {
//		HashMap m = new HashMap();
//		Map m = new HashMap();
		HashMap<Integer, String> m = new HashMap<Integer, String>();
		
		m.put(104, "Meghama");
		m.put(105, "New car");
		m.put(106,"Kiran");
		m.put(101, "Kiran");
		m.put(102, "Kumar");
		m.put(103, "Suvi");
//		m.put(100, 0);
		
		
		System.out.println(m); // {101=Kiran, 102=Kumar, 103=Suvi, 104=Meghama, 105=New car, 106=Kiran} 
		System.out.println("Get function : " +" "+m.get(103)); //Get function :  Suvi
		System.out.println("Remove function : " +" "+m.remove(101)); //Remove function :  Kiran
		// After removing the function
		System.out.println(m); //{102=Kumar, 103=Suvi, 104=Meghama, 105=New car, 106=Kiran}
		System.out.println(m.containsKey(102)); //true
		System.out.println(m.containsValue("Meghama")); //true
		System.out.println(m.containsKey(108)); //false
		System.out.println(m.containsValue("Megha")); //false(because value is not matchig exactly)
		System.out.println(m.keySet()); // [102, 103, 104, 105, 106]
		System.out.println(m.values()); // [Kumar, Suvi, Meghama, New car, Kiran]
		
		
		System.out.println(m);//{102=Kumar, 103=Suvi, 104=Meghama, 105=New car, 106=Kiran} //printing all key and values in list this is in flower bracket
		// entrySet() - get all the key and value pair in set format
		System.out.println("Printing entry set metnod" +"  "+m.entrySet());// [102=Kumar, 103=Suvi, 104=Meghama, 105=New car, 106=Kiran] // printing all key and values in set this is in square bracket
		
		//Clear() Size() to clear the map and to get the size
		
		//All values with for_loop
		for(Object i :m.values())
		{
			System.out.println(i);
		}
		//All Keys with for_loop
		/*for(Object i : m.keySet())
		{
			System.out.println(i+"   "+m.get(i));
		}*/
		
		//All Entries with for_loop
	    /*for(Map.Entry entry:m.entrySet()) //102   Kumar
		{
			System.out.println(entry.getKey()+"   "+entry.getValue());
		}*/
		
		
		//*********** Entry methods ***************
		//entry is an interface available inside map
		for (Map.Entry entry:m.entrySet()) {
			System.out.println(entry.getKey()+" "+entry.getValue());
			
		}
		
		//Iterator()
		Set s =m.entrySet();
		Iterator itrs=s.iterator();
		while(itrs.hasNext()) 
		{
			Map.Entry sit=(Entry) itrs.next();
			System.out.println(sit.getKey()+"    "+sit.getValue()); 
		}

	}	

}
