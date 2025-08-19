package day9_StringBuilder;

import java.util.Arrays;

public class MutableVsImmutable {

	public static void main(String[] args) {
		
		//Mutable - can change
		int a[]= {10,50,20,40,30};
		System.out.println(Arrays.toString(a));
		Arrays.sort(a);
		System.out.println(Arrays.toString(a));
		
		//immutable
		String s=new String("welcome");
		System.out.println(s);   //welcome
		
		String concatstring = s.concat("to java");
		System.out.println(s);  //welcome -- > we can not change 
		System.out.println(concatstring);  // we can add only new value
	}

}
