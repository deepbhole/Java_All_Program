package day5_loops;

public class ForLoopDemo {

	public static void main(String[] args) {
		
		// print 1....10 using for loop
		
		for(int i=1;i<=10;i++)
		{
			System.out.println(i);
		}
		
		//print 1....10 even numbers
		
		for(int j=2; j<=10;j+=2)
		{
			System.out.println(j);
		}

		//Example 4: print 1...10 like 1 odd 2 even.....10 even
		
		for(int k=1;k<=10;k++)
		{
			if(k%2==0)
			{
				System.out.println(k +" "+ "Even");
			}
			else
			{
				System.out.println(k +" "+ "Odd");
			}
		}
			
	}

}
