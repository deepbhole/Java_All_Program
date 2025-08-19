package day9_StringBuilder;

public class RemoveJunkInString {

	public static void main(String[] args) {
		
		String s= "a@!%$&^*(#$!@# latin string 0123467890";
		
		String s2= "!@##$$%^&&*$ selenium *&%^$#!@)( java";
		
		s = s.replaceAll("[^a-zA-Z0-9]","");
		System.out.println(s);
		
		s2= s2.replaceAll("[^a-zA-Z0-9]","");
		System.out.println(s2);
		//System.out.println(s2.trim());
		
		
		

	}

}
