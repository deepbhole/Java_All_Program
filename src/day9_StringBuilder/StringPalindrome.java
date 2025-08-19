package day9_StringBuilder;

import java.util.Scanner;

public class StringPalindrome {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String:");
		String str = sc.next();
		String org_str =str;
		String rev ="";
		int len = str.length();
		for(int i=len-1; i>=0; i--)
		{
			rev = rev+ str.charAt(i);
		}
		System.out.println("Reverse String is:"+ rev);
	
		
	   if(org_str.equals(rev))
	   {
		   System.out.println(org_str + ":MAMADIs Palindrome String");
	   }
	   else
	   {
		   System.out.println(org_str + ":Is Not Palindrome String");
	   }
	}   

}
