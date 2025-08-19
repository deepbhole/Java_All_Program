package day9_StringBuilder;

public class RemoveWhiteSpace {

	public static void main(String[] args) {
		
		String str = "Automation   Selenium   with     Java";
	
		System.out.println("Before removing white space:" + str);
		str = str.replaceAll("\\s","");
		System.out.println("After removing white space:" + str);
		

	}

}
