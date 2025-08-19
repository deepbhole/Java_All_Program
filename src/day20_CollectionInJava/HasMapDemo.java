package day20_CollectionInJava;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class HasMapDemo {

	public static void main(String[] args) {
		
		//Declaration
		//HashMap map =new HashMap();
		//Map hm= new HashMap();
		HashMap<Integer,String> hm = new HashMap<Integer,String>();
		
		//Adding paris in HashMap
		hm.put(101,"John");
		hm.put(102,"Scott");
		hm.put(103,"Mary");
		hm.put(104,"Scott");
		hm.put(102,"David");  //Duplicat not allowed
		
		System.out.println(hm);  //{101=John, 102=David, 103=Mary, 104=Scott}
		System.out.println("------------------------------");
		//Size of Map
		System.out.println("Size of HashMap:"+ hm.size());
		 System.out.println("------------------------------");
		
		//remove pair
		hm.remove(103);
		System.out.println("After removing pair:"+hm);
		
		//access value  of the key
		System.out.println(hm.get(102));
		
		//get all the keys from hashmap
		System.out.println(hm.keySet());   //[101, 102, 104]
		System.out.println(hm.values());  //[John, David, Scott]
		
		System.out.println(hm.entrySet() ); //[101=John, 102=David, 104=Scott]
		System.out.println("------------------------------");
		//Read all the value using for..each (normal for loop not working bcoz its indexed)
		//Using for..each
		for(int k:hm.keySet())
		{
			System.out.println(k+" "+hm.get(k));
		}
		System.out.println("------------------------------");
		//Using iterator
		 Iterator<Entry<Integer,String>> it=hm.entrySet().iterator();
		 while(it.hasNext())
		 {
			 System.out.println(it.next());
			// Entry<Integer,String>entry = it.next();
			// System.out.println(entry.getKey()+" "+entry.getValue());
		 }
		 
		 //claearing all in Hashmap
		 hm.clear();
		 System.out.println(hm.isEmpty());  //true

	}

}
