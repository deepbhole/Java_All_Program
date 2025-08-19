package day17_Wrapper_DataCon_AccessMod;

public class DataConversionMethods {

	public static void main(String[] args) {
		
		//String -->int
		//String s="welcome";   //cannot convert to int
		
		String s1="10";
		String s2="20";
		System.out.println(Integer.parseInt(s1)+Integer.parseInt(s2));
		
		//String -->double
		String s3="20.5";
		String s4="30.5";
		System.out.println(Double.parseDouble(s3)+Double.parseDouble(s4));
		
		//String --->boolean
		String s5="true";
		String s6="true";
		System.out.println(Boolean.parseBoolean(s5));
		System.out.println(Boolean.parseBoolean(s6));
		
		//integer, double, boolean char ----->String
		int a=10;
		double d=10.5;
		char c ='A';
		boolean bool=true;
		
		String s=String.valueOf(a);
		System.out.println(s);
		
	    s=String.valueOf(d);
		System.out.println(d);
		
		s=String.valueOf(c);
		System.out.println(c);
		
		s=String.valueOf(bool);
		System.out.println(bool);

	}

}
