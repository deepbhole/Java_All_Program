package day4_ConditionalStmt;

public class SmallestOf3Numbers {

	public static void main(String[] args) {
		
		int a=10, b=2, c=5;
		
		if(a<b && a<c)
		{
			System.out.println("a is smallest:" + a);
		}
		else if(b<a && b<c)
		{
			System.out.println("b is samllest:" + b);
		}
		else
		{
			System.out.println("C is samllest:" + c);
		}
		

	}

}
