package day9_StringBuilder;

public class StringComparison {

	public static void main(String[] args) {
		
		//Case1
		/*
		String s1="welcome";
		String s2="welcome";
		
		System.out.println(s1==s2); //true
		System.out.println(s1.equals(s2)); //true
		*/
		
		//Case2
		String s1= new String("welcome");
		String s2 = new String("welcome");
		System.out.println(s1);
		System.out.println(s2);
		
		System.out.println(s1==s2); // false  - to compare the object
		System.out.println(s1.equals(s2)); //true -  to comparer value of Object

	}

}
