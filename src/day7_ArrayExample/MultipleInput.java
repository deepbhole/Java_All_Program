package day7_ArrayExample;

import java.util.Scanner;

public class MultipleInput {

	public static void main(String[] args) {


		Scanner sc = new Scanner(System.in);
		
		/*
		System.out.println("Enter First Number:");
		int num1 = sc.nextInt();
		
		System.out.println("Enter Second Number:");
		int num2 = sc.nextInt();
		
		System.out.println("Addition of 2 Numbers:" + (num1+num2));
		*/
		
		System.out.println("Enter the Name:");
		String s1 = sc.next();
		System.out.println("Your Name is:" + s1);
		
		System.out.println("Enter the Age:");
		int num = sc.nextInt();
		System.out.println("Your Age is:" + num);
		
		System.out.println("Enter unknown value");
		Object value=sc.next();
		System.out.println(value);
		
		

	}

}
