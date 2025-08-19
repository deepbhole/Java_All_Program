package day4_ConditionalStmt;


/*
 a=10, b=20, c=30
 a>b and a>c  --a is largest
 b>a and b>c  --b is largest
 c>a and c>b  --c is largest
 */
public class Largestof3Numbers {

	public static void main(String[] args) {
		
		int a=40, b=20, c=30;
		
		if(a>b && a>c)
		{
			System.out.println("A is largest number:" + a);
		}
		else if(b>a && b>c)
		{
			System.out.println("A is largest number:" + b);
		}
		else
		{
			System.out.println("C is largest number:" + c);
		}
		
	}

}
