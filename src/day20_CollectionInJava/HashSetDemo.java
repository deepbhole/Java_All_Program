package day20_CollectionInJava;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetDemo {

	public static void main(String[] args) {
		
		//Declaration
		
		HashSet myset = new HashSet(); //for hetrogenious data
		//Set myset = new HashSet();
		//HashSet <String>myset = new HashSet<String>(); //for Homogenious data
		
		//adding element to shahset
		myset.add(100);    //
		myset.add(10.5);
		myset.add("welcome");
		myset.add(true);
		myset.add('A');
		myset.add(100);
		myset.add(null);
		myset.add(null);  //duplicate/null data not allowed
		
		//Printing hashset
		System.out.println(myset);
		//[null, A, 100, 10.5, welcome, true]  //Insertion order is not reserved(index)
		
		//Size of hashset
		System.out.println("Size of HashSet:" + myset.size());  //6
		
		//removing element from hashset
		myset.remove(10.5); // 10.5 is value (not an index)
		System.out.println("After removing hashSet:"+ myset); //[null, A, 100, welcome, true]
		
		//Insert elemnet in shahset not possible
		
		//Access spacific element not possible directly(workaround is available)
		//Conver HasSet to ArrayList
		ArrayList al = new ArrayList(myset);
		System.out.println(al);  //[null, A, 100, welcome, true]
		System.out.println(al.get(02)); //100
		
		//Read all the value using for..each (normal for loop not working bcoz its indexed)
		for(Object x:myset)
		{
			System.out.println(x);
		}
		 System.out.println("------------------------------");
		//Using iterator
		Iterator <Object>it=myset.iterator();
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		 System.out.println("------------------------------");
		//claearing all the element in hashSet
		myset.clear();
		System.out.println(myset.isEmpty());  //true
		
		
	}

}
