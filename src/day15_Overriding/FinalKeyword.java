package day15_Overriding;

class Test
{
	final int x =100;
}

public class FinalKeyword {

	public static void main(String[] args) {
		
		Test st = new Test();
		//st.x=200;   // incorrect, bcoz x is final variable
		System.out.println(st.x);

	}

}
