package day9_StringBuilder;

public class ReverseString {

	public static void main(String[] args) {
		
		//Approach 1   - length(), charAt()
		/*
		String s= "Selenium";
		String rev ="";
		
		for(int i=s.length()-1; i>=0; i--)
		{
			rev = rev+ s.charAt(i);
		}
		System.out.println("Reverse String is:"+ rev);
		*/
		//Approach 2 - without using string method
		/*
		String s="Pradeep";
		String rev="";
		
		char a[]=s.toCharArray();
		for(int i=a.length-1; i>=0; i--)
		{
			rev += a[i];
		}
		System.out.println("Reverse String is:"+ rev);
		*/ 
		
		//Approach3 using StringBuffer class
		/*StringBuffer s =new StringBuffer("welcome");
		System.out.println("Reverse String is:"+s.reverse());
		*/
		//Approach 4 - Using StringBuilder class
		StringBuilder s =new StringBuilder("welcome");
		System.out.println("Reverse String is:"+s.reverse());
	}

}
