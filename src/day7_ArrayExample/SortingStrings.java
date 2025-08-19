package day7_ArrayExample;

import java.util.Arrays;

public class SortingStrings {

	public static void main(String[] args) {
		
		char c[]= {'D','C','B','A'};
		String s[]= {"scott","marry","john","David"};
		
		System.out.println("Before Sorting....." + Arrays.toString(c) + Arrays.toString(s));
		
		Arrays.sort(s);
		Arrays.sort(c);
		System.out.println("After Sorting....." + Arrays.toString(c) + Arrays.toString(s));
	}

}
