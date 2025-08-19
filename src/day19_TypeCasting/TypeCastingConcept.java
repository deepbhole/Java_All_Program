package day19_TypeCasting;

//Up casting - converting value from smaller  --> larger (Automatic Process)
// int -->long
//float -->double

//Down casting - converting value from larger --> smaller (Manual  Process)
//long -->int
//double -->float

public class TypeCastingConcept {

	public static void main(String[] args) {
		
		//Up casting 
		/*
		int intvalue = 100;
		long longvalue = intvalue;
		System.out.println(longvalue);
		*/
		//float floatvalue = 10.5F;
		//double doublevalue = floatvalue;
		//System.out.println(doublevalue);
		
		//Down casting
		//long longvalue = 10000;
		//int intvalue = (int)longvalue;
		//System.out.println(intvalue);
		
		double doublevalue = 125.55;
		float floatvalue= (float)doublevalue;
		System.out.println(floatvalue);

	}

}
