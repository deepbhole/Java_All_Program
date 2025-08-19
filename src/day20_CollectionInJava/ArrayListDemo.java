package day20_CollectionInJava;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListDemo {

	public static void main(String[] args) {
		 
		//Declaration
		
		ArrayList mylist=new ArrayList();      //for Hetrogenious data
		//List mylist = new ArrayList();
		//ArrayList<String> mylist = new ArrayList<String>(); //for Homogenious data
		
		//adding data into arraylist
		mylist.add(100);
		mylist.add(10.5);
		mylist.add("welcome");
		mylist.add('A');
		mylist.add(true);
		mylist.add(100);      //duplicate data allowed
		mylist.add(null);
		mylist.add(null);    ////duplicate data allowed
		
		//Size of arraylist
		System.out.println("Size of arraylist:" + mylist.size());  //Size of arraylist:8
		
		//Printing arraylist
		System.out.println("Printing data from arralist:"+ mylist);  //Printing data from arralist:[100, 10.5, welcome, A, true, 100, null, null]
		
		//Remove element from arraylist
		
		mylist.remove(5);  //here 5 is index of element
		System.out.println("After removing data from arralist:"+ mylist);
		
		//Insert element to arraylist
		mylist.add(5, 200);
		System.out.println("After Insert Printing data from arralist:"+ mylist); 
		//After Insert Printing data from arralist:[100, 10.5, welcome, A, true, 200, null]
		
		//Modify element in the arraylist(modify/replace/change)
		mylist.set(2, "welcome");
		System.out.println("After Modify Printing data from arralist:"+ mylist);
		//After Modify Printing data from arralist:[100, 10.5, Python, A, true, 200, null]
		
		//access spacific element from arraylist
		System.out.println(mylist.get(2)); //here 2 is index of Python
		System.out.println("------------------------------");
		//Reading all the element from arraylist
		//using normal for loop
		
		for(int i=0; i<mylist.size(); i++)
		{
			System.out.println(mylist.get(i));
		}
		System.out.println("------------------------------");
		//using for...each loop
		for(Object x:mylist)
		{
			System.out.println(x);
		}
		System.out.println("------------------------------");
		
		//using iterator
		 Iterator it=mylist.iterator();
		 while(it.hasNext())
		 {
			 System.out.println(it.next());
		 }
		//Cheking arraylist is empty or not
		 System.out.println("Is arraylist emprt..?" + mylist.isEmpty());
		 System.out.println("------------------------------");
		 
		 //remove all the day  in arraylist
		 ArrayList mylist2 = new ArrayList();
		 mylist2.add(10.5);
		 mylist2.add("welcome");
		 System.out.println("New arraylist:" + mylist2);
		 
		 mylist.removeAll(mylist2);
		 System.out.println("After removing multiple element:" + mylist);
		 
		 //removw all the element/clear
		 mylist.clear();
		 System.out.println("Is arraylist is empty..?"+ mylist.isEmpty());  //true
		 System.out.println("My arraylist:" + mylist);
	}

}
 