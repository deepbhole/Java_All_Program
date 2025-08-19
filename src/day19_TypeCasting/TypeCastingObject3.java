package day19_TypeCasting;

//a b=(c) d;

public class TypeCastingObject3 {

	public static void main(String[] args) {

		//Ex1
		//Object o=new String("welcome");
		//StringBuffer sb=(StringBuffer) o;   //Rule1 -yes, Rule2 -yes, rule3 -failed

		//Ex2
		//String s=new String("welcome");
		//StringBuffer sb=(StringBuffer) s;  //Rule1 -failed

		//Ex3
		//Object o=new String("welcome");
		//StringBuffer sb=(Stringr) o;   //Rule1 -passed, Rule2- failed

		//Ex4
		//String s=new String("welcome");
		//StringBuffer sb=(String) s;   //Rule1 -passed, Rule2- failed
		
		//Ex5
		Object o=new String("welcome");
		String  s=(String) o;      //Rule1 -passed, Rule2- passes, Rule3 -passed
		System.out.println(s);
		
	}

}
