package day8_StringMethod;

import java.util.Arrays;

public class StringMethods {

	public static void main(String[] args) {
		
		//String s="Welcome";
		//String s=new String("Welcome");
		//System.out.println(s);
		
		
		//length() - returns length of a string(number of characters)
		String s="Welcome";
		int l=s.length();
		System.out.println(l);  //Output is 7
		System.out.println("Welcome".length());   //Output is 7
		
		//concat() - joining strings
		String s1 = "Welcome";
		String s2 = "Java";
		String s3 = "Automation";
		
		System.out.println(s1+s2);   //WelcomeJava
		System.out.println(	s1.concat(s2));   //WelcomeJava
		System.out.println(	s1.concat(s2).concat(s3));   //WelcomeJavaAutomation  for joining 3 string
		
		//trim() - remove spaces right and left side
		s="   Welcome   ";
		
		System.out.println(s);   //print string along with spaces
		System.out.println("Before trim:" + s.length());
		System.out.println(s.trim());
		System.out.println("After trim:" + s.trim().length());
		
		//charAt()  - returns a character form a string based on index
		 s= "Welcome";
		 System.out.println(s.charAt(3));
		 
		//contains()  
		System.out.println(s.contains("Wel"));  //true
		System.out.println(s.contains("come")); //true
		System.out.println(s.contains("wel"));  //false
		System.out.println(s.contains("COME")); //false
		
		s1="welcome";
		s2="welcome";
		System.out.println(s1==s2);  //true
		System.out.println(s1.equals(s2)); //true
		System.out.println(s1.equals("Welcome"));  //false - case sensitivity  
		System.out.println(s1.equalsIgnoreCase("Welcome"));  //true   - not case sensitivity 
		
		//replace()  - to replace single multiple(sequence) char of a string
		s="welcome to selenium java selenium ptyhon selenium c#";
	    String s4 = s.replace('j', 'J');
		System.out.println(s4);
		
		String s5=s.replace("java", ".Net");
		System.out.println(s5);
		
		//substring - to extract substring from main string
		//starting index - 0
		//ending index - 1
		s="Selenium";
		System.out.println(s.substring(1,5));
		System.out.println(s.substring(0,3));
		
		//toUpperCase  toLowerCase
		System.out.println(s.toUpperCase());  //WELCOME
		System.out.println(s.toLowerCase());  //welcome
		
		//split() - split the string into multiple parts based on delimiter
		s="abc123@gmail.com";
		String a[] = s.split("@");
		System.out.println(a[0]);
		System.out.println(a[1]);
		
		System.out.println(Arrays.toString(a)); //[abc123, gmail.com]
		
		//Ex1
		String amount = "$15,20,55";
		System.out.println(amount.replace("$",""));   // 15,20,55
		System.out.println(amount.replace("$","").replace(",", ""));   //152055
		
		//Ex2
		s="abc,123@xyz";
		String arr1[]=s.split(",");
		System.out.println(Arrays.toString(arr1));
		
		String arr2[]=arr1[1].split("@");
		System.out.println(Arrays.toString(arr2));   //[123, xyz]
		
		System.out.println(arr1[0]);  //abc
		System.out.println(arr2[0]);  //123@xyz
		System.out.println(arr2[1]); 
		
		//Ex3
		s="abc 132 xyz";
		String ar[]=s.split(",");
		System.out.println(Arrays.toString(ar));
		
		//* % ^ & ( ) - you cannot use as delimiters
		
		//Ex4
		String name = "John Kenedy";
		System.out.println(name.contains("john"));  //false
		System.out.println(name.replace('J', 'j').contains("john"));   //true
		
		
		
	}

}
