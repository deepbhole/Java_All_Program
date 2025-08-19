package day3_Operator_Expression;

public class TernarryOperator {

	public static void main(String[] args) {
		
		//var=exp ? result1 : result2:
		
		int a=200, b=300;
		
		int x=(a>b)? a: b;
		System.out.println(x);
		 
		@SuppressWarnings("unused")
		int y=(1==2)?100:200;
		System.out.println(y);
		
		int person_age = 15;
		String res = (person_age>=18)? "Eligible": "Not Eligible";
		System.out.println(res);

	}

}
